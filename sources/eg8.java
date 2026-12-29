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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class eg8 extends zgb {
    public final /* synthetic */ lmb A0;
    public final /* synthetic */ y73 B0;
    public final /* synthetic */ tg8 C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eg8(tg8 tg8Var, Context context, y73 y73Var, lmb lmbVar, y73 y73Var2) {
        super(context, y73Var);
        this.C0 = tg8Var;
        this.A0 = lmbVar;
        this.B0 = y73Var2;
    }

    @Override // zgb
    public final void F(nn nnVar) {
        if (nnVar != null) {
            tg8 tg8Var = this.C0;
            if (tg8Var.u1 != null) {
                TLRPC.Document document = nnVar.document;
                if (document == null) {
                    document = cn.e(tg8Var.g2, nnVar.documentId);
                }
                if (document != null) {
                    ag8 ag8Var = tg8Var.G0;
                    y73 y73Var = this.B0;
                    o41 h = new v41(ag8Var, y73Var).h(document, 2, new wy6((Object) this, (Object) this.A0, (Object) y73Var, (byte) 5));
                    if (h != null) {
                        h.a = 1;
                        h.k(true);
                    }
                }
            }
        }
    }

    @Override // zgb
    public final void G(CharacterStyle characterStyle, View view) {
        lmb lmbVar = this.A0;
        e eVar = lmbVar.f;
        boolean z = characterStyle instanceof c7f;
        tg8 tg8Var = this.C0;
        if (z) {
            k2d b2 = mk7.w1(tg8Var.g2).b2(Utilities.B(((c7f) characterStyle).getURL()));
            if (b2 != null) {
                mk7.w1(tg8Var.g2).N3(b2, null, eVar, 0);
                return;
            }
            return;
        }
        if (!(characterStyle instanceof z6f)) {
            if (characterStyle instanceof URLSpan) {
                M(2, ((URLSpan) characterStyle).getURL(), characterStyle, characterStyle instanceof b7f);
                return;
            }
            if (characterStyle instanceof y6f) {
                ((y6f) characterStyle).a();
                new v41(tg8Var.G0, this.B0).i(fj6.M0(2131743609, null)).j();
                return;
            } else {
                if (characterStyle instanceof ClickableSpan) {
                    ((ClickableSpan) characterStyle).onClick(view);
                    return;
                }
                return;
            }
        }
        String url = ((z6f) characterStyle).getURL();
        if (url != null && (url.startsWith("#") || url.startsWith("$"))) {
            if (url.contains("@")) {
                lmbVar.L(new kl5(url, null));
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
            bundle.putString("hashtag", url);
            lmbVar.L(new gu6(bundle, null));
            return;
        }
        String c = f21.c(url);
        if (c == null) {
            M(0, url, characterStyle, false);
            return;
        }
        String lowerCase = c.toLowerCase();
        if (url.startsWith("@")) {
            mk7.w1(tg8Var.g2).M3(lowerCase, eVar, 0, null);
        } else {
            M(0, url, characterStyle, false);
        }
    }

    @Override // zgb
    public final void H(final URLSpan uRLSpan, final View view, qwa qwaVar) {
        String str;
        final String url = uRLSpan.getURL();
        String url2 = uRLSpan.getURL();
        try {
            try {
                Uri parse = Uri.parse(url2);
                url2 = f21.x(parse, null, null, f21.a(parse.getHost()), null);
            } catch (Exception e) {
                ug4.g(e, false);
            }
            str = URLDecoder.decode(url2.replaceAll("\\+", "%2b"), "UTF-8");
        } catch (Exception e2) {
            ug4.g(e2, true);
            str = url2;
        }
        try {
            performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        Context context = getContext();
        final y73 y73Var = this.B0;
        dz0 dz0Var = new dz0(1, (ule) y73Var, context, false);
        dz0Var.D();
        dz0Var.R = str;
        dz0Var.S = false;
        dz0Var.T = true;
        tg8 tg8Var = this.C0;
        sg8 sg8Var = tg8Var.s1;
        CharSequence[] charSequenceArr = (sg8Var == null || sg8Var.a()) ? new CharSequence[]{fj6.M0(2131747349, null), fj6.M0(2131751690, null)} : new CharSequence[]{fj6.M0(2131747349, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: cg8
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                eg8 eg8Var = eg8.this;
                if (i == 0) {
                    eg8Var.G(uRLSpan, view);
                } else if (i == 1) {
                    nm.g(url);
                    new v41(eg8Var.C0.G0, y73Var).k(false).j();
                }
            }
        };
        dz0Var.O = charSequenceArr;
        dz0Var.N = onClickListener;
        dz0Var.J0 = new n1(qwaVar, (byte) 29);
        dz0Var.E(yle.u0(yle.b5, y73Var));
        ((cmb) tg8Var.u1).h(dz0Var);
    }

    @Override // zgb
    public final void I(ugb ugbVar) {
        if (ugbVar == null) {
            return;
        }
        final TLRPC.Document document = ugbVar.g;
        final byte b = 1;
        tg8 tg8Var = this.C0;
        lmb lmbVar = this.A0;
        final y73 y73Var = this.B0;
        if (document != null) {
            h16 I = h16.I(lmbVar.w, y73Var, tg8Var.o0);
            I.i = (byte) 3;
            I.d0(-nm.M(8.0f), 0.0f);
            final byte b2 = 0;
            I.l(R.drawable.msg_saved, fj6.M0(2131744142, null), new Runnable(this) { // from class: bg8
                public final /* synthetic */ eg8 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    y73 y73Var2 = y73Var;
                    TLRPC.Document document2 = document;
                    eg8 eg8Var = this.b;
                    switch (b3) {
                        case 0:
                            tg8 tg8Var2 = eg8Var.C0;
                            oha B = oha.B(tg8Var2.g2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = t9f.h(tg8Var2.g2).e();
                            sg8 sg8Var = tg8Var2.s1;
                            B.q0(mha.g(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, sg8Var != null ? sg8Var.a : null, null, false));
                            new v41(tg8Var2.G0, y73Var2).Q(R.raw.saved_messages, 36, nm.S2(fj6.M0(2131744141, null), -1, 2, new sd((byte) 15), null)).k(true);
                            break;
                        default:
                            tg8 tg8Var3 = eg8Var.C0;
                            wod wodVar = new wod();
                            z5c z5cVar = new z5c((byte) 0);
                            wodVar.id = z5cVar;
                            z5cVar.id = document2.id;
                            z5cVar.access_hash = document2.access_hash;
                            z5cVar.file_reference = document2.file_reference;
                            if (MediaController.x().U0 != null && MediaController.x().U0.b == t9f.h(tg8Var3.g2).e()) {
                                hk7 hk7Var = MediaController.x().U0;
                                hk7Var.c.add(0, hk7Var.d(document2));
                                hk7Var.e();
                            }
                            ConnectionsManager.getInstance(tg8Var3.g2).sendRequest(wodVar, null);
                            new v41(tg8Var3.G0, y73Var2).Q(R.raw.ic_save_to_music, 36, fj6.M0(2131744143, null)).k(true);
                            break;
                    }
                }
            }, document instanceof TLRPC.TL_document);
            I.b(R.drawable.msg_tone_add, fj6.M0(2131744144, null), new Runnable(this) { // from class: bg8
                public final /* synthetic */ eg8 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    y73 y73Var2 = y73Var;
                    TLRPC.Document document2 = document;
                    eg8 eg8Var = this.b;
                    switch (b3) {
                        case 0:
                            tg8 tg8Var2 = eg8Var.C0;
                            oha B = oha.B(tg8Var2.g2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = t9f.h(tg8Var2.g2).e();
                            sg8 sg8Var = tg8Var2.s1;
                            B.q0(mha.g(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, sg8Var != null ? sg8Var.a : null, null, false));
                            new v41(tg8Var2.G0, y73Var2).Q(R.raw.saved_messages, 36, nm.S2(fj6.M0(2131744141, null), -1, 2, new sd((byte) 15), null)).k(true);
                            break;
                        default:
                            tg8 tg8Var3 = eg8Var.C0;
                            wod wodVar = new wod();
                            z5c z5cVar = new z5c((byte) 0);
                            wodVar.id = z5cVar;
                            z5cVar.id = document2.id;
                            z5cVar.access_hash = document2.access_hash;
                            z5cVar.file_reference = document2.file_reference;
                            if (MediaController.x().U0 != null && MediaController.x().U0.b == t9f.h(tg8Var3.g2).e()) {
                                hk7 hk7Var = MediaController.x().U0;
                                hk7Var.c.add(0, hk7Var.d(document2));
                                hk7Var.e();
                            }
                            ConnectionsManager.getInstance(tg8Var3.g2).sendRequest(wodVar, null);
                            new v41(tg8Var3.G0, y73Var2).Q(R.raw.ic_save_to_music, 36, fj6.M0(2131744143, null)).k(true);
                            break;
                    }
                }
            }, false);
            I.c0();
            return;
        }
        if (ugbVar.e && ugbVar.b != null && ugbVar.d != null) {
            Bundle bundle = new Bundle();
            long longValue = ugbVar.b.longValue();
            Long l = ugbVar.b;
            if (longValue >= 0) {
                bundle.putLong("user_id", l.longValue());
            } else {
                bundle.putLong("chat_id", -l.longValue());
            }
            bundle.putInt("message_id", ugbVar.d.intValue());
            lmbVar.L(new yv1(bundle));
            return;
        }
        if (ugbVar.b == null || ugbVar.c == null) {
            o41 Q = new v41(tg8Var.G0, y73Var).Q(R.raw.error, 36, fj6.M0(2131744080, null));
            Q.a = 3;
            Q.k(true);
        } else {
            mk7.w1(tg8Var.g2).S1().f0(ugbVar.c.intValue(), ugbVar.b.longValue(), new bw0((Object) this, (Object) ugbVar, (Object) lmbVar, (Object) y73Var, (byte) 15));
        }
    }

    public final void M(int i, String str, CharacterStyle characterStyle, boolean z) {
        oke okeVar;
        if (z || nm.I3(str)) {
            y73 y73Var = this.B0;
            lmb lmbVar = this.A0;
            if (i == 0 || i == 2) {
                qk.o0(lmbVar.f, str, true, true, true, (!(characterStyle instanceof b7f) || (okeVar = ((b7f) characterStyle).a) == null || (okeVar.a & 1024) == 0) ? false : true, null, null, y73Var);
                return;
            } else {
                if (i == 1) {
                    qk.o0(lmbVar.f, str, true, true, false, false, null, null, y73Var);
                    return;
                }
                return;
            }
        }
        if (i == 0) {
            f21.s(getContext(), Uri.parse(str), true, true, null);
        } else if (i == 1) {
            f21.s(getContext(), Uri.parse(str), false, false, null);
        } else if (i == 2) {
            f21.s(getContext(), Uri.parse(str), false, true, null);
        }
    }
}
