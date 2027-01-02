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
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class q88 extends p4b {
    public final /* synthetic */ v9b A0;
    public final /* synthetic */ e53 B0;
    public final /* synthetic */ f98 C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q88(f98 f98Var, Context context, e53 e53Var, v9b v9bVar, e53 e53Var2) {
        super(context, e53Var);
        this.C0 = f98Var;
        this.A0 = v9bVar;
        this.B0 = e53Var2;
    }

    @Override // p4b
    public final void F(pn pnVar) {
        if (pnVar != null) {
            f98 f98Var = this.C0;
            if (f98Var.u1 != null) {
                dsb dsbVar = pnVar.document;
                if (dsbVar == null) {
                    dsbVar = en.e(f98Var.g2, pnVar.documentId);
                }
                if (dsbVar != null) {
                    m88 m88Var = f98Var.G0;
                    e53 e53Var = this.B0;
                    w31 h = new d41(m88Var, e53Var).h(dsbVar, 2, new rq6((Object) this, (Object) this.A0, (Object) e53Var, (byte) 5));
                    if (h != null) {
                        h.a = 1;
                        h.k(true);
                    }
                }
            }
        }
    }

    @Override // p4b
    public final void G(CharacterStyle characterStyle, View view) {
        v9b v9bVar = this.A0;
        e eVar = v9bVar.f;
        boolean z = characterStyle instanceof gff;
        f98 f98Var = this.C0;
        if (z) {
            w8d b2 = rd7.w1(f98Var.g2).b2(Utilities.B(((gff) characterStyle).getURL()));
            if (b2 != null) {
                rd7.w1(f98Var.g2).N3(b2, null, eVar, 0);
                return;
            }
            return;
        }
        if (!(characterStyle instanceof dff)) {
            if (characterStyle instanceof URLSpan) {
                M(2, ((URLSpan) characterStyle).getURL(), characterStyle, characterStyle instanceof fff);
                return;
            }
            if (characterStyle instanceof cff) {
                ((cff) characterStyle).a();
                new d41(f98Var.G0, this.B0).i(md6.M0(2131743545, null)).j();
                return;
            } else {
                if (characterStyle instanceof ClickableSpan) {
                    ((ClickableSpan) characterStyle).onClick(view);
                    return;
                }
                return;
            }
        }
        String url = ((dff) characterStyle).getURL();
        if (url != null && (url.startsWith("#") || url.startsWith("$"))) {
            if (url.contains("@")) {
                v9bVar.L(new lg5(url, null));
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
            bundle.putString("hashtag", url);
            v9bVar.L(new do6(bundle, null));
            return;
        }
        String c = i4h.c(url);
        if (c == null) {
            M(0, url, characterStyle, false);
            return;
        }
        String lowerCase = c.toLowerCase();
        if (url.startsWith("@")) {
            rd7.w1(f98Var.g2).M3(lowerCase, eVar, 0, null);
        } else {
            M(0, url, characterStyle, false);
        }
    }

    @Override // p4b
    public final void H(final URLSpan uRLSpan, final View view, kqa kqaVar) {
        String str;
        final String url = uRLSpan.getURL();
        String url2 = uRLSpan.getURL();
        try {
            try {
                Uri parse = Uri.parse(url2);
                url2 = i4h.x(parse, null, null, i4h.a(parse.getHost()), null);
            } catch (Exception e) {
                xc4.g(e, false);
            }
            str = URLDecoder.decode(url2.replaceAll("\\+", "%2b"), "UTF-8");
        } catch (Exception e2) {
            xc4.g(e2, true);
            str = url2;
        }
        try {
            performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        Context context = getContext();
        final e53 e53Var = this.B0;
        ny0 ny0Var = new ny0(1, (ave) e53Var, context, false);
        ny0Var.D();
        ny0Var.R = str;
        ny0Var.S = false;
        ny0Var.T = true;
        f98 f98Var = this.C0;
        e98 e98Var = f98Var.s1;
        CharSequence[] charSequenceArr = (e98Var == null || e98Var.a()) ? new CharSequence[]{md6.M0(2131747349, null), md6.M0(2131751690, null)} : new CharSequence[]{md6.M0(2131747349, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: o88
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                q88 q88Var = q88.this;
                if (i == 0) {
                    q88Var.G(uRLSpan, view);
                } else if (i == 1) {
                    pm.g(url);
                    new d41(q88Var.C0.G0, e53Var).k(false).j();
                }
            }
        };
        ny0Var.O = charSequenceArr;
        ny0Var.N = onClickListener;
        ny0Var.J0 = new n1(kqaVar, (byte) 29);
        ny0Var.E(eve.u0(eve.b5, e53Var));
        ((n9b) f98Var.u1).h(ny0Var);
    }

    @Override // p4b
    public final void I(k4b k4bVar) {
        if (k4bVar == null) {
            return;
        }
        final dsb dsbVar = k4bVar.g;
        final byte b = 1;
        f98 f98Var = this.C0;
        v9b v9bVar = this.A0;
        final e53 e53Var = this.B0;
        if (dsbVar != null) {
            uv5 I = uv5.I(v9bVar.w, e53Var, f98Var.o0);
            I.i = (byte) 3;
            I.d0(-pm.M(8.0f), 0.0f);
            final byte b2 = 0;
            I.l(R.drawable.msg_saved, md6.M0(2131744105, null), new Runnable(this) { // from class: n88
                public final /* synthetic */ q88 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    e53 e53Var2 = e53Var;
                    dsb dsbVar2 = dsbVar;
                    q88 q88Var = this.b;
                    switch (b3) {
                        case 0:
                            f98 f98Var2 = q88Var.C0;
                            u6a B = u6a.B(f98Var2.g2);
                            rsb rsbVar = (rsb) dsbVar2;
                            long e = yhf.h(f98Var2.g2).e();
                            e98 e98Var = f98Var2.s1;
                            B.q0(s6a.b(rsbVar, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, e98Var != null ? e98Var.a : null, null, false));
                            new d41(f98Var2.G0, e53Var2).Q(R.raw.saved_messages, 36, pm.S2(md6.M0(2131744104, null), -1, 2, new ud((byte) 15), null)).k(true);
                            break;
                        default:
                            f98 f98Var3 = q88Var.C0;
                            dyd dydVar = new dyd();
                            izb izbVar = new izb((byte) 0);
                            dydVar.id = izbVar;
                            izbVar.id = dsbVar2.id;
                            izbVar.access_hash = dsbVar2.access_hash;
                            izbVar.file_reference = dsbVar2.file_reference;
                            if (MediaController.x().U0 != null && MediaController.x().U0.b == yhf.h(f98Var3.g2).e()) {
                                md7 md7Var = MediaController.x().U0;
                                md7Var.c.add(0, md7Var.d(dsbVar2));
                                md7Var.e();
                            }
                            ConnectionsManager.getInstance(f98Var3.g2).sendRequest(dydVar, null);
                            new d41(f98Var3.G0, e53Var2).Q(R.raw.ic_save_to_music, 36, md6.M0(2131744106, null)).k(true);
                            break;
                    }
                }
            }, dsbVar instanceof rsb);
            I.b(R.drawable.msg_tone_add, md6.M0(2131744107, null), new Runnable(this) { // from class: n88
                public final /* synthetic */ q88 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    e53 e53Var2 = e53Var;
                    dsb dsbVar2 = dsbVar;
                    q88 q88Var = this.b;
                    switch (b3) {
                        case 0:
                            f98 f98Var2 = q88Var.C0;
                            u6a B = u6a.B(f98Var2.g2);
                            rsb rsbVar = (rsb) dsbVar2;
                            long e = yhf.h(f98Var2.g2).e();
                            e98 e98Var = f98Var2.s1;
                            B.q0(s6a.b(rsbVar, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, e98Var != null ? e98Var.a : null, null, false));
                            new d41(f98Var2.G0, e53Var2).Q(R.raw.saved_messages, 36, pm.S2(md6.M0(2131744104, null), -1, 2, new ud((byte) 15), null)).k(true);
                            break;
                        default:
                            f98 f98Var3 = q88Var.C0;
                            dyd dydVar = new dyd();
                            izb izbVar = new izb((byte) 0);
                            dydVar.id = izbVar;
                            izbVar.id = dsbVar2.id;
                            izbVar.access_hash = dsbVar2.access_hash;
                            izbVar.file_reference = dsbVar2.file_reference;
                            if (MediaController.x().U0 != null && MediaController.x().U0.b == yhf.h(f98Var3.g2).e()) {
                                md7 md7Var = MediaController.x().U0;
                                md7Var.c.add(0, md7Var.d(dsbVar2));
                                md7Var.e();
                            }
                            ConnectionsManager.getInstance(f98Var3.g2).sendRequest(dydVar, null);
                            new d41(f98Var3.G0, e53Var2).Q(R.raw.ic_save_to_music, 36, md6.M0(2131744106, null)).k(true);
                            break;
                    }
                }
            }, false);
            I.c0();
            return;
        }
        if (k4bVar.e && k4bVar.b != null && k4bVar.d != null) {
            Bundle bundle = new Bundle();
            long longValue = k4bVar.b.longValue();
            Long l = k4bVar.b;
            if (longValue >= 0) {
                bundle.putLong("user_id", l.longValue());
            } else {
                bundle.putLong("chat_id", -l.longValue());
            }
            bundle.putInt("message_id", k4bVar.d.intValue());
            v9bVar.L(new ku1(bundle));
            return;
        }
        if (k4bVar.b == null || k4bVar.c == null) {
            w31 Q = new d41(f98Var.G0, e53Var).Q(R.raw.error, 36, md6.M0(2131744043, null));
            Q.a = 3;
            Q.k(true);
        } else {
            rd7.w1(f98Var.g2).S1().f0(k4bVar.c.intValue(), k4bVar.b.longValue(), new mv0((Object) this, (Object) k4bVar, (Object) v9bVar, (Object) e53Var, (byte) 15));
        }
    }

    public final void M(int i, String str, CharacterStyle characterStyle, boolean z) {
        ute uteVar;
        if (z || pm.I3(str)) {
            e53 e53Var = this.B0;
            v9b v9bVar = this.A0;
            if (i == 0 || i == 2) {
                sk.o0(v9bVar.f, str, true, true, true, (!(characterStyle instanceof fff) || (uteVar = ((fff) characterStyle).a) == null || (uteVar.a & 1024) == 0) ? false : true, null, null, e53Var);
                return;
            } else {
                if (i == 1) {
                    sk.o0(v9bVar.f, str, true, true, false, false, null, null, e53Var);
                    return;
                }
                return;
            }
        }
        if (i == 0) {
            i4h.s(getContext(), Uri.parse(str), true, true, null);
        } else if (i == 1) {
            i4h.s(getContext(), Uri.parse(str), false, false, null);
        } else if (i == 2) {
            i4h.s(getContext(), Uri.parse(str), false, true, null);
        }
    }
}
