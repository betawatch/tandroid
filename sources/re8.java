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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class re8 extends hhb {
    public final /* synthetic */ smb x0;
    public final /* synthetic */ s83 y0;
    public final /* synthetic */ hf8 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public re8(hf8 hf8Var, Context context, s83 s83Var, smb smbVar, s83 s83Var2) {
        super(context, s83Var);
        this.z0 = hf8Var;
        this.x0 = smbVar;
        this.y0 = s83Var2;
    }

    @Override // hhb
    public final void F(bn bnVar) {
        if (bnVar != null) {
            hf8 hf8Var = this.z0;
            if (hf8Var.r1 != null) {
                TLRPC.Document document = bnVar.document;
                if (document == null) {
                    document = qm.e(hf8Var.d2, bnVar.documentId);
                }
                if (document != null) {
                    ne8 ne8Var = hf8Var.D0;
                    s83 s83Var = this.y0;
                    e41 h = new m41(ne8Var, s83Var).h(document, 2, new au7((Object) this, (Object) this.x0, (Object) s83Var, (byte) 2));
                    if (h != null) {
                        h.a = 1;
                        h.k(true);
                    }
                }
            }
        }
    }

    @Override // hhb
    public final void G(CharacterStyle characterStyle, View view) {
        smb smbVar = this.x0;
        e eVar = smbVar.f;
        boolean z = characterStyle instanceof ric;
        hf8 hf8Var = this.z0;
        if (z) {
            TLRPC.User X1 = oj7.s1(hf8Var.d2).X1(Utilities.A(((ric) characterStyle).getURL()));
            if (X1 != null) {
                oj7.s1(hf8Var.d2).J3(X1, null, eVar, 0);
                return;
            }
            return;
        }
        if (!(characterStyle instanceof oic)) {
            if (characterStyle instanceof URLSpan) {
                M(2, ((URLSpan) characterStyle).getURL(), characterStyle, characterStyle instanceof qic);
                return;
            }
            if (characterStyle instanceof nic) {
                ((nic) characterStyle).a();
                new m41(hf8Var.D0, this.y0).i(ki6.M0(2131743750, null)).j();
                return;
            } else {
                if (characterStyle instanceof ClickableSpan) {
                    ((ClickableSpan) characterStyle).onClick(view);
                    return;
                }
                return;
            }
        }
        String url = ((oic) characterStyle).getURL();
        if (url != null && (url.startsWith("#") || url.startsWith("$"))) {
            if (url.contains("@")) {
                smbVar.L(new gl5(url, null));
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
            bundle.putString("hashtag", url);
            smbVar.L(new zs6(bundle, null));
            return;
        }
        String c = v11.c(url);
        if (c == null) {
            M(0, url, characterStyle, false);
            return;
        }
        String lowerCase = c.toLowerCase();
        if (url.startsWith("@")) {
            oj7.s1(hf8Var.d2).I3(lowerCase, eVar, 0, null);
        } else {
            M(0, url, characterStyle, false);
        }
    }

    @Override // hhb
    public final void H(final URLSpan uRLSpan, final View view, g8b g8bVar) {
        String str;
        final String url = uRLSpan.getURL();
        String url2 = uRLSpan.getURL();
        try {
            try {
                Uri parse = Uri.parse(url2);
                url2 = v11.x(parse, null, null, v11.a(parse.getHost()), null);
            } catch (Exception e) {
                cg4.g(e, false);
            }
            str = URLDecoder.decode(url2.replaceAll("\\+", "%2b"), "UTF-8");
        } catch (Exception e2) {
            cg4.g(e2, true);
            str = url2;
        }
        try {
            performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        Context context = getContext();
        final s83 s83Var = this.y0;
        vy0 vy0Var = new vy0(1, (cyb) s83Var, context, false);
        vy0Var.G();
        vy0Var.O = str;
        vy0Var.P = false;
        vy0Var.Q = true;
        hf8 hf8Var = this.z0;
        gf8 gf8Var = hf8Var.p1;
        CharSequence[] charSequenceArr = (gf8Var == null || gf8Var.a()) ? new CharSequence[]{ki6.M0(2131747459, null), ki6.M0(2131751726, null)} : new CharSequence[]{ki6.M0(2131747459, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: pe8
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                re8 re8Var = re8.this;
                if (i == 0) {
                    re8Var.G(uRLSpan, view);
                } else if (i == 1) {
                    bm.g(url);
                    new m41(re8Var.z0.D0, s83Var).k(false).j();
                }
            }
        };
        vy0Var.L = charSequenceArr;
        vy0Var.K = onClickListener;
        vy0Var.G0 = new o1(g8bVar, (byte) 29);
        vy0Var.H(gyb.u0(gyb.b5, s83Var));
        ((jmb) hf8Var.r1).h(vy0Var);
    }

    @Override // hhb
    public final void I(chb chbVar) {
        if (chbVar == null) {
            return;
        }
        final TLRPC.Document document = chbVar.g;
        final byte b = 1;
        hf8 hf8Var = this.z0;
        smb smbVar = this.x0;
        final s83 s83Var = this.y0;
        if (document != null) {
            v06 I = v06.I(smbVar.w, s83Var, hf8Var.l0);
            I.i = (byte) 3;
            I.d0(-bm.M(8.0f), 0.0f);
            final byte b2 = 0;
            I.l(R.drawable.msg_saved, ki6.M0(2131744282, null), new Runnable(this) { // from class: oe8
                public final /* synthetic */ re8 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    s83 s83Var2 = s83Var;
                    TLRPC.Document document2 = document;
                    re8 re8Var = this.b;
                    switch (b3) {
                        case 0:
                            hf8 hf8Var2 = re8Var.z0;
                            tga B = tga.B(hf8Var2.d2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = ilc.h(hf8Var2.d2).e();
                            gf8 gf8Var = hf8Var2.p1;
                            B.q0(rga.f(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, gf8Var != null ? gf8Var.a : null, null, false));
                            new m41(hf8Var2.D0, s83Var2).Q(R.raw.saved_messages, 36, bm.Q2(ki6.M0(2131744281, null), -1, 2, new vc((byte) 15), null)).k(true);
                            break;
                        default:
                            hf8 hf8Var3 = re8Var.z0;
                            TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_account_saveMusic.id = tL_inputDocument;
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            if (MediaController.y().R0 != null && MediaController.y().R0.b == ilc.h(hf8Var3.d2).e()) {
                                jj7 jj7Var = MediaController.y().R0;
                                jj7Var.c.add(0, jj7Var.d(document2));
                                jj7Var.e();
                            }
                            ConnectionsManager.getInstance(hf8Var3.d2).sendRequest(tL_account_saveMusic, null);
                            new m41(hf8Var3.D0, s83Var2).Q(R.raw.ic_save_to_music, 36, ki6.M0(2131744283, null)).k(true);
                            break;
                    }
                }
            }, document instanceof TLRPC.TL_document);
            I.b(R.drawable.msg_tone_add, ki6.M0(2131744284, null), new Runnable(this) { // from class: oe8
                public final /* synthetic */ re8 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    s83 s83Var2 = s83Var;
                    TLRPC.Document document2 = document;
                    re8 re8Var = this.b;
                    switch (b3) {
                        case 0:
                            hf8 hf8Var2 = re8Var.z0;
                            tga B = tga.B(hf8Var2.d2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = ilc.h(hf8Var2.d2).e();
                            gf8 gf8Var = hf8Var2.p1;
                            B.q0(rga.f(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, gf8Var != null ? gf8Var.a : null, null, false));
                            new m41(hf8Var2.D0, s83Var2).Q(R.raw.saved_messages, 36, bm.Q2(ki6.M0(2131744281, null), -1, 2, new vc((byte) 15), null)).k(true);
                            break;
                        default:
                            hf8 hf8Var3 = re8Var.z0;
                            TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_account_saveMusic.id = tL_inputDocument;
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            if (MediaController.y().R0 != null && MediaController.y().R0.b == ilc.h(hf8Var3.d2).e()) {
                                jj7 jj7Var = MediaController.y().R0;
                                jj7Var.c.add(0, jj7Var.d(document2));
                                jj7Var.e();
                            }
                            ConnectionsManager.getInstance(hf8Var3.d2).sendRequest(tL_account_saveMusic, null);
                            new m41(hf8Var3.D0, s83Var2).Q(R.raw.ic_save_to_music, 36, ki6.M0(2131744283, null)).k(true);
                            break;
                    }
                }
            }, false);
            I.c0();
            return;
        }
        if (chbVar.e && chbVar.b != null && chbVar.d != null) {
            Bundle bundle = new Bundle();
            long longValue = chbVar.b.longValue();
            Long l = chbVar.b;
            if (longValue >= 0) {
                bundle.putLong("user_id", l.longValue());
            } else {
                bundle.putLong("chat_id", -l.longValue());
            }
            bundle.putInt("message_id", chbVar.d.intValue());
            smbVar.L(new gw1(bundle));
            return;
        }
        if (chbVar.b == null || chbVar.c == null) {
            e41 Q = new m41(hf8Var.D0, s83Var).Q(R.raw.error, 36, ki6.M0(2131744221, null));
            Q.a = 3;
            Q.k(true);
        } else {
            oj7.s1(hf8Var.d2).O1().f0(chbVar.c.intValue(), chbVar.b.longValue(), new tv0((Object) this, (Object) chbVar, (Object) smbVar, (Object) s83Var, (byte) 15));
        }
    }

    public final void M(int i, String str, CharacterStyle characterStyle, boolean z) {
        zwb zwbVar;
        if (z || bm.G3(str)) {
            s83 s83Var = this.y0;
            smb smbVar = this.x0;
            if (i == 0 || i == 2) {
                dk.o0(smbVar.f, str, true, true, true, (!(characterStyle instanceof qic) || (zwbVar = ((qic) characterStyle).a) == null || (zwbVar.a & 1024) == 0) ? false : true, null, null, s83Var);
                return;
            } else {
                if (i == 1) {
                    dk.o0(smbVar.f, str, true, true, false, false, null, null, s83Var);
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
