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
import org.telegram.tlgen.TLMethod_account_saveMusic;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class gg8 extends bjb {
    public final /* synthetic */ qob x0;
    public final /* synthetic */ n83 y0;
    public final /* synthetic */ vg8 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gg8(vg8 vg8Var, Context context, n83 n83Var, qob qobVar, n83 n83Var2) {
        super(context, n83Var);
        this.z0 = vg8Var;
        this.x0 = qobVar;
        this.y0 = n83Var2;
    }

    @Override // bjb
    public final void F(bn bnVar) {
        if (bnVar != null) {
            vg8 vg8Var = this.z0;
            if (vg8Var.r1 != null) {
                TLRPC.Document document = bnVar.document;
                if (document == null) {
                    document = qm.e(vg8Var.d2, bnVar.documentId);
                }
                if (document != null) {
                    cg8 cg8Var = vg8Var.D0;
                    n83 n83Var = this.y0;
                    b41 h = new j41(cg8Var, n83Var).h(document, 2, new dv7((Object) this, (Object) this.x0, (Object) n83Var, (byte) 2));
                    if (h != null) {
                        h.a = 1;
                        h.k(true);
                    }
                }
            }
        }
    }

    @Override // bjb
    public final void G(CharacterStyle characterStyle, View view) {
        qob qobVar = this.x0;
        e eVar = qobVar.f;
        boolean z = characterStyle instanceof flc;
        vg8 vg8Var = this.z0;
        if (z) {
            TLRPC.User Z1 = pk7.u1(vg8Var.d2).Z1(Utilities.A(((flc) characterStyle).getURL()));
            if (Z1 != null) {
                pk7.u1(vg8Var.d2).L3(Z1, null, eVar, 0);
                return;
            }
            return;
        }
        if (!(characterStyle instanceof clc)) {
            if (characterStyle instanceof URLSpan) {
                M(2, ((URLSpan) characterStyle).getURL(), characterStyle, characterStyle instanceof elc);
                return;
            }
            if (characterStyle instanceof blc) {
                ((blc) characterStyle).a();
                new j41(vg8Var.D0, this.y0).i(wi6.M0(2131743671, null)).j();
                return;
            } else {
                if (characterStyle instanceof ClickableSpan) {
                    ((ClickableSpan) characterStyle).onClick(view);
                    return;
                }
                return;
            }
        }
        String url = ((clc) characterStyle).getURL();
        if (url != null && (url.startsWith("#") || url.startsWith("$"))) {
            if (url.contains("@")) {
                qobVar.L(new rl5(url, null));
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
            bundle.putString("hashtag", url);
            qobVar.L(new bu6(bundle, null));
            return;
        }
        String c = s11.c(url);
        if (c == null) {
            M(0, url, characterStyle, false);
            return;
        }
        String lowerCase = c.toLowerCase();
        if (url.startsWith("@")) {
            pk7.u1(vg8Var.d2).K3(lowerCase, eVar, 0, null);
        } else {
            M(0, url, characterStyle, false);
        }
    }

    @Override // bjb
    public final void H(final URLSpan uRLSpan, final View view, mcb mcbVar) {
        String str;
        final String url = uRLSpan.getURL();
        String url2 = uRLSpan.getURL();
        try {
            try {
                Uri parse = Uri.parse(url2);
                url2 = s11.x(parse, null, null, s11.a(parse.getHost()), null);
            } catch (Exception e) {
                zf4.g(e, false);
            }
            str = URLDecoder.decode(url2.replaceAll("\\+", "%2b"), "UTF-8");
        } catch (Exception e2) {
            zf4.g(e2, true);
            str = url2;
        }
        try {
            performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        Context context = getContext();
        final n83 n83Var = this.y0;
        ry0 ry0Var = new ry0(1, (k0c) n83Var, context, false);
        ry0Var.F();
        ry0Var.O = str;
        ry0Var.P = false;
        ry0Var.Q = true;
        vg8 vg8Var = this.z0;
        ug8 ug8Var = vg8Var.p1;
        CharSequence[] charSequenceArr = (ug8Var == null || ug8Var.a()) ? new CharSequence[]{wi6.M0(2131747410, null), wi6.M0(2131751723, null)} : new CharSequence[]{wi6.M0(2131747410, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: eg8
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                gg8 gg8Var = gg8.this;
                if (i == 0) {
                    gg8Var.G(uRLSpan, view);
                } else if (i == 1) {
                    bm.g(url);
                    new j41(gg8Var.z0.D0, n83Var).k(false).j();
                }
            }
        };
        ry0Var.L = charSequenceArr;
        ry0Var.K = onClickListener;
        ry0Var.G0 = new o1(mcbVar, (byte) 29);
        ry0Var.G(p0c.u0(p0c.b5, n83Var));
        ((hob) vg8Var.r1).h(ry0Var);
    }

    @Override // bjb
    public final void I(wib wibVar) {
        if (wibVar == null) {
            return;
        }
        final TLRPC.Document document = wibVar.g;
        final byte b = 1;
        vg8 vg8Var = this.z0;
        qob qobVar = this.x0;
        final n83 n83Var = this.y0;
        if (document != null) {
            g16 I = g16.I(qobVar.w, n83Var, vg8Var.l0);
            I.i = (byte) 3;
            I.d0(-bm.M(8.0f), 0.0f);
            final byte b2 = 0;
            I.l(R.drawable.msg_saved, wi6.M0(2131744203, null), new Runnable(this) { // from class: dg8
                public final /* synthetic */ gg8 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    n83 n83Var2 = n83Var;
                    TLRPC.Document document2 = document;
                    gg8 gg8Var = this.b;
                    switch (b3) {
                        case 0:
                            vg8 vg8Var2 = gg8Var.z0;
                            pia B = pia.B(vg8Var2.d2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = znc.h(vg8Var2.d2).e();
                            ug8 ug8Var = vg8Var2.p1;
                            B.q0(nia.f(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, ug8Var != null ? ug8Var.a : null, null, false));
                            new j41(vg8Var2.D0, n83Var2).Q(R.raw.saved_messages, 36, bm.R2(wi6.M0(2131744202, null), -1, 2, new vc((byte) 15), null)).k(true);
                            break;
                        default:
                            vg8 vg8Var3 = gg8Var.z0;
                            TLMethod_account_saveMusic tLMethod_account_saveMusic = new TLMethod_account_saveMusic();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tLMethod_account_saveMusic.id = tL_inputDocument;
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            if (MediaController.y().R0 != null && MediaController.y().R0.b == znc.h(vg8Var3.d2).e()) {
                                kk7 kk7Var = MediaController.y().R0;
                                kk7Var.c.add(0, kk7Var.d(document2));
                                kk7Var.e();
                            }
                            ConnectionsManager.getInstance(vg8Var3.d2).sendRequest(tLMethod_account_saveMusic, null);
                            new j41(vg8Var3.D0, n83Var2).Q(R.raw.ic_save_to_music, 36, wi6.M0(2131744204, null)).k(true);
                            break;
                    }
                }
            }, document instanceof TLRPC.TL_document);
            I.b(R.drawable.msg_tone_add, wi6.M0(2131744205, null), new Runnable(this) { // from class: dg8
                public final /* synthetic */ gg8 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    n83 n83Var2 = n83Var;
                    TLRPC.Document document2 = document;
                    gg8 gg8Var = this.b;
                    switch (b3) {
                        case 0:
                            vg8 vg8Var2 = gg8Var.z0;
                            pia B = pia.B(vg8Var2.d2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = znc.h(vg8Var2.d2).e();
                            ug8 ug8Var = vg8Var2.p1;
                            B.q0(nia.f(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, ug8Var != null ? ug8Var.a : null, null, false));
                            new j41(vg8Var2.D0, n83Var2).Q(R.raw.saved_messages, 36, bm.R2(wi6.M0(2131744202, null), -1, 2, new vc((byte) 15), null)).k(true);
                            break;
                        default:
                            vg8 vg8Var3 = gg8Var.z0;
                            TLMethod_account_saveMusic tLMethod_account_saveMusic = new TLMethod_account_saveMusic();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tLMethod_account_saveMusic.id = tL_inputDocument;
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            if (MediaController.y().R0 != null && MediaController.y().R0.b == znc.h(vg8Var3.d2).e()) {
                                kk7 kk7Var = MediaController.y().R0;
                                kk7Var.c.add(0, kk7Var.d(document2));
                                kk7Var.e();
                            }
                            ConnectionsManager.getInstance(vg8Var3.d2).sendRequest(tLMethod_account_saveMusic, null);
                            new j41(vg8Var3.D0, n83Var2).Q(R.raw.ic_save_to_music, 36, wi6.M0(2131744204, null)).k(true);
                            break;
                    }
                }
            }, false);
            I.c0();
            return;
        }
        if (wibVar.e && wibVar.b != null && wibVar.d != null) {
            Bundle bundle = new Bundle();
            long longValue = wibVar.b.longValue();
            Long l = wibVar.b;
            if (longValue >= 0) {
                bundle.putLong("user_id", l.longValue());
            } else {
                bundle.putLong("chat_id", -l.longValue());
            }
            bundle.putInt("message_id", wibVar.d.intValue());
            qobVar.L(new zv1(bundle));
            return;
        }
        if (wibVar.b == null || wibVar.c == null) {
            b41 Q = new j41(vg8Var.D0, n83Var).Q(R.raw.error, 36, wi6.M0(2131744142, null));
            Q.a = 3;
            Q.k(true);
        } else {
            pk7.u1(vg8Var.d2).Q1().f0(wibVar.c.intValue(), wibVar.b.longValue(), new pv0((Object) this, (Object) wibVar, (Object) qobVar, (Object) n83Var, (byte) 15));
        }
    }

    public final void M(int i, String str, CharacterStyle characterStyle, boolean z) {
        gzb gzbVar;
        if (z || bm.H3(str)) {
            n83 n83Var = this.y0;
            qob qobVar = this.x0;
            if (i == 0 || i == 2) {
                dk.o0(qobVar.f, str, true, true, true, (!(characterStyle instanceof elc) || (gzbVar = ((elc) characterStyle).a) == null || (gzbVar.a & 1024) == 0) ? false : true, null, null, n83Var);
                return;
            } else {
                if (i == 1) {
                    dk.o0(qobVar.f, str, true, true, false, false, null, null, n83Var);
                    return;
                }
                return;
            }
        }
        if (i == 0) {
            s11.s(getContext(), Uri.parse(str), true, true, null);
        } else if (i == 1) {
            s11.s(getContext(), Uri.parse(str), false, false, null);
        } else if (i == 2) {
            s11.s(getContext(), Uri.parse(str), false, true, null);
        }
    }
}
