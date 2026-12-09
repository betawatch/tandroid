// default package

import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.View;
import java.net.URLDecoder;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class sd8 extends ufb {
    public final /* synthetic */ zkb x0;
    public final /* synthetic */ g83 y0;
    public final /* synthetic */ ie8 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sd8(ie8 ie8Var, Context context, g83 g83Var, zkb zkbVar, g83 g83Var2) {
        super(context, g83Var);
        this.z0 = ie8Var;
        this.x0 = zkbVar;
        this.y0 = g83Var2;
    }

    @Override // ufb
    public final void F(bn bnVar) {
        if (bnVar != null) {
            ie8 ie8Var = this.z0;
            if (ie8Var.q1 != null) {
                TLRPC.Document document = bnVar.document;
                if (document == null) {
                    document = qm.e(ie8Var.c2, bnVar.documentId);
                }
                if (document != null) {
                    od8 od8Var = ie8Var.C0;
                    g83 g83Var = this.y0;
                    e41 h = new m41(od8Var, g83Var).h(document, 2, new cg7((Object) this, (Object) this.x0, (Object) g83Var, (byte) 3));
                    if (h != null) {
                        h.a = 1;
                        h.k(true);
                    }
                }
            }
        }
    }

    @Override // ufb
    public final void G(CharacterStyle characterStyle, View view) {
        zkb zkbVar = this.x0;
        e eVar = zkbVar.f;
        boolean z = characterStyle instanceof zgc;
        ie8 ie8Var = this.z0;
        if (z) {
            TLRPC.User X1 = xi7.s1(ie8Var.c2).X1(Utilities.A(((zgc) characterStyle).getURL()));
            if (X1 != null) {
                xi7.s1(ie8Var.c2).J3(X1, null, eVar, 0);
                return;
            }
            return;
        }
        if (!(characterStyle instanceof wgc)) {
            if (characterStyle instanceof URLSpan) {
                M(2, ((URLSpan) characterStyle).getURL(), characterStyle, characterStyle instanceof ygc);
                return;
            }
            if (characterStyle instanceof vgc) {
                ((vgc) characterStyle).a();
                new m41(ie8Var.C0, this.y0).i(kh6.M0(2131743780, null)).j();
                return;
            } else {
                if (characterStyle instanceof ClickableSpan) {
                    ((ClickableSpan) characterStyle).onClick(view);
                    return;
                }
                return;
            }
        }
        String url = ((wgc) characterStyle).getURL();
        if (url != null && (url.startsWith("#") || url.startsWith("$"))) {
            if (url.contains("@")) {
                zkbVar.L(new hk5(url, null));
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
            bundle.putString("hashtag", url);
            zkbVar.L(new as6(bundle, null));
            return;
        }
        String c = v11.c(url);
        if (c == null) {
            M(0, url, characterStyle, false);
            return;
        }
        String lowerCase = c.toLowerCase();
        if (url.startsWith("@")) {
            xi7.s1(ie8Var.c2).I3(lowerCase, eVar, 0, null);
        } else {
            M(0, url, characterStyle, false);
        }
    }

    @Override // ufb
    public final void H(final URLSpan uRLSpan, final View view, n7b n7bVar) {
        String str;
        final String url = uRLSpan.getURL();
        String url2 = uRLSpan.getURL();
        try {
            try {
                Uri parse = Uri.parse(url2);
                url2 = v11.x(parse, null, null, v11.a(parse.getHost()), null);
            } catch (Exception e) {
                mf4.g(e, false);
            }
            str = URLDecoder.decode(url2.replaceAll("\\+", "%2b"), "UTF-8");
        } catch (Exception e2) {
            mf4.g(e2, true);
            str = url2;
        }
        try {
            performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        Context context = getContext();
        final g83 g83Var = this.y0;
        vy0 vy0Var = new vy0(1, (iwb) g83Var, context, false);
        vy0Var.G();
        vy0Var.O = str;
        vy0Var.P = false;
        vy0Var.Q = true;
        ie8 ie8Var = this.z0;
        he8 he8Var = ie8Var.o1;
        CharSequence[] charSequenceArr = (he8Var == null || he8Var.a()) ? new CharSequence[]{kh6.M0(2131747483, null), kh6.M0(2131751725, null)} : new CharSequence[]{kh6.M0(2131747483, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: qd8
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                sd8 sd8Var = sd8.this;
                if (i == 0) {
                    sd8Var.G(uRLSpan, view);
                } else if (i == 1) {
                    bm.g(url);
                    new m41(sd8Var.z0.C0, g83Var).k(false).j();
                }
            }
        };
        vy0Var.L = charSequenceArr;
        vy0Var.K = onClickListener;
        vy0Var.G0 = new o1(n7bVar, (byte) 29);
        vy0Var.H(nwb.w0(nwb.h5, g83Var));
        ((qkb) ie8Var.q1).h(vy0Var);
    }

    @Override // ufb
    public final void I(pfb pfbVar) {
        if (pfbVar == null) {
            return;
        }
        final TLRPC.Document document = pfbVar.g;
        final byte b = 1;
        ie8 ie8Var = this.z0;
        zkb zkbVar = this.x0;
        final g83 g83Var = this.y0;
        if (document != null) {
            wz5 I = wz5.I(zkbVar.w, g83Var, ie8Var.k0);
            I.i = (byte) 3;
            I.d0(-bm.M(8.0f), 0.0f);
            final byte b2 = 0;
            I.l(R.drawable.msg_saved, kh6.M0(2131744312, null), new Runnable(this) { // from class: pd8
                public final /* synthetic */ sd8 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    g83 g83Var2 = g83Var;
                    TLRPC.Document document2 = document;
                    sd8 sd8Var = this.b;
                    switch (b3) {
                        case 0:
                            ie8 ie8Var2 = sd8Var.z0;
                            qfa B = qfa.B(ie8Var2.c2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = njc.h(ie8Var2.c2).e();
                            he8 he8Var = ie8Var2.o1;
                            B.q0(ofa.f(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, he8Var != null ? he8Var.a : null, null, false));
                            new m41(ie8Var2.C0, g83Var2).Q(R.raw.saved_messages, 36, bm.Q2(kh6.M0(2131744311, null), -1, 2, new vc((byte) 15), null)).k(true);
                            break;
                        default:
                            ie8 ie8Var3 = sd8Var.z0;
                            TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_account_saveMusic.id = tL_inputDocument;
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            if (MediaController.z().R0 != null && MediaController.z().R0.b == njc.h(ie8Var3.c2).e()) {
                                si7 si7Var = MediaController.z().R0;
                                si7Var.c.add(0, si7Var.d(document2));
                                si7Var.e();
                            }
                            ConnectionsManager.getInstance(ie8Var3.c2).sendRequest(tL_account_saveMusic, null);
                            new m41(ie8Var3.C0, g83Var2).Q(R.raw.ic_save_to_music, 36, kh6.M0(2131744313, null)).k(true);
                            break;
                    }
                }
            }, document instanceof TLRPC.TL_document);
            I.b(R.drawable.msg_tone_add, kh6.M0(2131744314, null), new Runnable(this) { // from class: pd8
                public final /* synthetic */ sd8 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    g83 g83Var2 = g83Var;
                    TLRPC.Document document2 = document;
                    sd8 sd8Var = this.b;
                    switch (b3) {
                        case 0:
                            ie8 ie8Var2 = sd8Var.z0;
                            qfa B = qfa.B(ie8Var2.c2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = njc.h(ie8Var2.c2).e();
                            he8 he8Var = ie8Var2.o1;
                            B.q0(ofa.f(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, he8Var != null ? he8Var.a : null, null, false));
                            new m41(ie8Var2.C0, g83Var2).Q(R.raw.saved_messages, 36, bm.Q2(kh6.M0(2131744311, null), -1, 2, new vc((byte) 15), null)).k(true);
                            break;
                        default:
                            ie8 ie8Var3 = sd8Var.z0;
                            TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_account_saveMusic.id = tL_inputDocument;
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            if (MediaController.z().R0 != null && MediaController.z().R0.b == njc.h(ie8Var3.c2).e()) {
                                si7 si7Var = MediaController.z().R0;
                                si7Var.c.add(0, si7Var.d(document2));
                                si7Var.e();
                            }
                            ConnectionsManager.getInstance(ie8Var3.c2).sendRequest(tL_account_saveMusic, null);
                            new m41(ie8Var3.C0, g83Var2).Q(R.raw.ic_save_to_music, 36, kh6.M0(2131744313, null)).k(true);
                            break;
                    }
                }
            }, false);
            I.c0();
            return;
        }
        if (pfbVar.e && pfbVar.b != null && pfbVar.d != null) {
            Bundle bundle = new Bundle();
            long longValue = pfbVar.b.longValue();
            Long l = pfbVar.b;
            if (longValue >= 0) {
                bundle.putLong("user_id", l.longValue());
            } else {
                bundle.putLong("chat_id", -l.longValue());
            }
            bundle.putInt("message_id", pfbVar.d.intValue());
            zkbVar.L(new kw1(bundle));
            return;
        }
        if (pfbVar.b == null || pfbVar.c == null) {
            e41 Q = new m41(ie8Var.C0, g83Var).Q(R.raw.error, 36, kh6.M0(2131744251, null));
            Q.a = 3;
            Q.k(true);
        } else {
            xi7.s1(ie8Var.c2).O1().f0(pfbVar.c.intValue(), pfbVar.b.longValue(), new tv0((Object) this, (Object) pfbVar, (Object) zkbVar, (Object) g83Var, (byte) 15));
        }
    }

    public final void M(int i, String str, CharacterStyle characterStyle, boolean z) {
        fvb fvbVar;
        if (z || bm.G3(str)) {
            g83 g83Var = this.y0;
            zkb zkbVar = this.x0;
            if (i == 0 || i == 2) {
                dk.o0(zkbVar.f, str, true, true, true, (!(characterStyle instanceof ygc) || (fvbVar = ((ygc) characterStyle).a) == null || (fvbVar.a & 1024) == 0) ? false : true, null, null, g83Var);
                return;
            } else {
                if (i == 1) {
                    dk.o0(zkbVar.f, str, true, true, false, false, null, null, g83Var);
                    return;
                }
                return;
            }
        }
        if (i == 0) {
            v11.s(getContext(), Uri.parse(str), true, true, null);
        } else if (i == 1) {
            v11.s(getContext(), Uri.parse(str), false, false, null);
        } else if (i == 2) {
            v11.s(getContext(), Uri.parse(str), false, true, null);
        }
    }
}
