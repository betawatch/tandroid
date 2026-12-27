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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class ql8 extends rpb {
    public final /* synthetic */ gvb A0;
    public final /* synthetic */ ta3 B0;
    public final /* synthetic */ fm8 C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ql8(fm8 fm8Var, Context context, ta3 ta3Var, gvb gvbVar, ta3 ta3Var2) {
        super(context, ta3Var);
        this.C0 = fm8Var;
        this.A0 = gvbVar;
        this.B0 = ta3Var2;
    }

    @Override // rpb
    public final void F(ao aoVar) {
        if (aoVar != null) {
            fm8 fm8Var = this.C0;
            if (fm8Var.u1 != null) {
                TLRPC.Document document = aoVar.document;
                if (document == null) {
                    document = pn.e(fm8Var.g2, aoVar.documentId);
                }
                if (document != null) {
                    ml8 ml8Var = fm8Var.G0;
                    ta3 ta3Var = this.B0;
                    p51 h = new w51(ml8Var, ta3Var).h(document, 2, new xm7((Object) this, (Object) this.A0, (Object) ta3Var, (byte) 3));
                    if (h != null) {
                        h.a = 1;
                        h.k(true);
                    }
                }
            }
        }
    }

    @Override // rpb
    public final void G(CharacterStyle characterStyle, View view) {
        gvb gvbVar = this.A0;
        e eVar = gvbVar.f;
        boolean z = characterStyle instanceof gbe;
        fm8 fm8Var = this.C0;
        if (z) {
            TLRPC.User b2 = wp7.w1(fm8Var.g2).b2(Utilities.A(((gbe) characterStyle).getURL()));
            if (b2 != null) {
                wp7.w1(fm8Var.g2).P3(b2, null, eVar, 0);
                return;
            }
            return;
        }
        if (!(characterStyle instanceof dbe)) {
            if (characterStyle instanceof URLSpan) {
                M(2, ((URLSpan) characterStyle).getURL(), characterStyle, characterStyle instanceof fbe);
                return;
            }
            if (characterStyle instanceof cbe) {
                ((cbe) characterStyle).a();
                new w51(fm8Var.G0, this.B0).i(oo6.M0(2131743643, null)).j();
                return;
            } else {
                if (characterStyle instanceof ClickableSpan) {
                    ((ClickableSpan) characterStyle).onClick(view);
                    return;
                }
                return;
            }
        }
        String url = ((dbe) characterStyle).getURL();
        if (url != null && (url.startsWith("#") || url.startsWith("$"))) {
            if (url.contains("@")) {
                gvbVar.L(new uq5(url, null));
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
            bundle.putString("hashtag", url);
            gvbVar.L(new jz6(bundle, null));
            return;
        }
        String c = f31.c(url);
        if (c == null) {
            M(0, url, characterStyle, false);
            return;
        }
        String lowerCase = c.toLowerCase();
        if (url.startsWith("@")) {
            wp7.w1(fm8Var.g2).O3(lowerCase, eVar, 0, null);
        } else {
            M(0, url, characterStyle, false);
        }
    }

    @Override // rpb
    public final void H(final URLSpan uRLSpan, final View view, ubb ubbVar) {
        String str;
        final String url = uRLSpan.getURL();
        String url2 = uRLSpan.getURL();
        try {
            try {
                Uri parse = Uri.parse(url2);
                url2 = f31.x(parse, null, null, f31.a(parse.getHost()), null);
            } catch (Exception e) {
                lk4.g(e, false);
            }
            str = URLDecoder.decode(url2.replaceAll("\\+", "%2b"), "UTF-8");
        } catch (Exception e2) {
            lk4.g(e2, true);
            str = url2;
        }
        try {
            performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        Context context = getContext();
        final ta3 ta3Var = this.B0;
        d01 d01Var = new d01(1, (bqd) ta3Var, context, false);
        d01Var.D();
        d01Var.R = str;
        d01Var.S = false;
        d01Var.T = true;
        fm8 fm8Var = this.C0;
        em8 em8Var = fm8Var.s1;
        CharSequence[] charSequenceArr = (em8Var == null || em8Var.a()) ? new CharSequence[]{oo6.M0(2131747382, null), oo6.M0(2131751690, null)} : new CharSequence[]{oo6.M0(2131747382, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: ol8
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ql8 ql8Var = ql8.this;
                if (i == 0) {
                    ql8Var.G(uRLSpan, view);
                } else if (i == 1) {
                    an.g(url);
                    new w51(ql8Var.C0.G0, ta3Var).k(false).j();
                }
            }
        };
        d01Var.O = charSequenceArr;
        d01Var.N = onClickListener;
        d01Var.J0 = new n1(ubbVar, (byte) 29);
        d01Var.E(fqd.u0(fqd.b5, ta3Var));
        ((xub) fm8Var.u1).h(d01Var);
    }

    @Override // rpb
    public final void I(mpb mpbVar) {
        if (mpbVar == null) {
            return;
        }
        final TLRPC.Document document = mpbVar.g;
        final byte b = 1;
        fm8 fm8Var = this.C0;
        gvb gvbVar = this.A0;
        final ta3 ta3Var = this.B0;
        if (document != null) {
            w66 I = w66.I(gvbVar.w, ta3Var, fm8Var.o0);
            I.i = (byte) 3;
            I.d0(-an.M(8.0f), 0.0f);
            final byte b2 = 0;
            I.l(R.drawable.msg_saved, oo6.M0(2131744175, null), new Runnable(this) { // from class: nl8
                public final /* synthetic */ ql8 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    ta3 ta3Var2 = ta3Var;
                    TLRPC.Document document2 = document;
                    ql8 ql8Var = this.b;
                    switch (b3) {
                        case 0:
                            fm8 fm8Var2 = ql8Var.C0;
                            xoa B = xoa.B(fm8Var2.g2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = aee.h(fm8Var2.g2).e();
                            em8 em8Var = fm8Var2.s1;
                            B.q0(voa.f(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, em8Var != null ? em8Var.a : null, null, false));
                            new w51(fm8Var2.G0, ta3Var2).Q(R.raw.saved_messages, 36, an.S2(oo6.M0(2131744174, null), -1, 2, new wd((byte) 15), null)).k(true);
                            break;
                        default:
                            fm8 fm8Var3 = ql8Var.C0;
                            osc oscVar = new osc();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            oscVar.id = tL_inputDocument;
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            if (MediaController.x().U0 != null && MediaController.x().U0.b == aee.h(fm8Var3.g2).e()) {
                                rp7 rp7Var = MediaController.x().U0;
                                rp7Var.c.add(0, rp7Var.d(document2));
                                rp7Var.e();
                            }
                            ConnectionsManager.getInstance(fm8Var3.g2).sendRequest(oscVar, null);
                            new w51(fm8Var3.G0, ta3Var2).Q(R.raw.ic_save_to_music, 36, oo6.M0(2131744176, null)).k(true);
                            break;
                    }
                }
            }, document instanceof TLRPC.TL_document);
            I.b(R.drawable.msg_tone_add, oo6.M0(2131744177, null), new Runnable(this) { // from class: nl8
                public final /* synthetic */ ql8 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    ta3 ta3Var2 = ta3Var;
                    TLRPC.Document document2 = document;
                    ql8 ql8Var = this.b;
                    switch (b3) {
                        case 0:
                            fm8 fm8Var2 = ql8Var.C0;
                            xoa B = xoa.B(fm8Var2.g2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = aee.h(fm8Var2.g2).e();
                            em8 em8Var = fm8Var2.s1;
                            B.q0(voa.f(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, em8Var != null ? em8Var.a : null, null, false));
                            new w51(fm8Var2.G0, ta3Var2).Q(R.raw.saved_messages, 36, an.S2(oo6.M0(2131744174, null), -1, 2, new wd((byte) 15), null)).k(true);
                            break;
                        default:
                            fm8 fm8Var3 = ql8Var.C0;
                            osc oscVar = new osc();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            oscVar.id = tL_inputDocument;
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            if (MediaController.x().U0 != null && MediaController.x().U0.b == aee.h(fm8Var3.g2).e()) {
                                rp7 rp7Var = MediaController.x().U0;
                                rp7Var.c.add(0, rp7Var.d(document2));
                                rp7Var.e();
                            }
                            ConnectionsManager.getInstance(fm8Var3.g2).sendRequest(oscVar, null);
                            new w51(fm8Var3.G0, ta3Var2).Q(R.raw.ic_save_to_music, 36, oo6.M0(2131744176, null)).k(true);
                            break;
                    }
                }
            }, false);
            I.c0();
            return;
        }
        if (mpbVar.e && mpbVar.b != null && mpbVar.d != null) {
            Bundle bundle = new Bundle();
            long longValue = mpbVar.b.longValue();
            Long l = mpbVar.b;
            if (longValue >= 0) {
                bundle.putLong("user_id", l.longValue());
            } else {
                bundle.putLong("chat_id", -l.longValue());
            }
            bundle.putInt("message_id", mpbVar.d.intValue());
            gvbVar.L(new qx1(bundle));
            return;
        }
        if (mpbVar.b == null || mpbVar.c == null) {
            p51 Q = new w51(fm8Var.G0, ta3Var).Q(R.raw.error, 36, oo6.M0(2131744114, null));
            Q.a = 3;
            Q.k(true);
        } else {
            wp7.w1(fm8Var.g2).S1().f0(mpbVar.c.intValue(), mpbVar.b.longValue(), new bx0((Object) this, (Object) mpbVar, (Object) gvbVar, (Object) ta3Var, (byte) 15));
        }
    }

    public final void M(int i, String str, CharacterStyle characterStyle, boolean z) {
        xod xodVar;
        if (z || an.I3(str)) {
            ta3 ta3Var = this.B0;
            gvb gvbVar = this.A0;
            if (i == 0 || i == 2) {
                dl.o0(gvbVar.f, str, true, true, true, (!(characterStyle instanceof fbe) || (xodVar = ((fbe) characterStyle).a) == null || (xodVar.a & 1024) == 0) ? false : true, null, null, ta3Var);
                return;
            } else {
                if (i == 1) {
                    dl.o0(gvbVar.f, str, true, true, false, false, null, null, ta3Var);
                    return;
                }
                return;
            }
        }
        if (i == 0) {
            f31.s(getContext(), Uri.parse(str), true, true, null);
        } else if (i == 1) {
            f31.s(getContext(), Uri.parse(str), false, false, null);
        } else if (i == 2) {
            f31.s(getContext(), Uri.parse(str), false, true, null);
        }
    }
}
