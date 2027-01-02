// default package

import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jv1 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ jv1(f88 f88Var, boolean z, a69 a69Var, View view) {
        this.a = (byte) 2;
        this.c = f88Var;
        this.b = z;
        this.d = a69Var;
        this.e = view;
    }

    @Override // xjf
    public final void a(Object obj) {
        w59 w59Var;
        dsb dsbVar;
        d41 d41Var;
        int i;
        int i2;
        String str;
        byte b = this.a;
        Object obj2 = this.e;
        boolean z = this.b;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj4;
                float f = ChatActivityEnterView.s9;
                ((bf) obj3).dismiss();
                h05 h05Var = new h05(chatActivityEnterView.getContext(), chatActivityEnterView.U, ((w8d) obj2).id, cp0.d(cp0.c(1, (List) obj)), null);
                h05Var.W0(z);
                h05Var.show();
                break;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                o11 o11Var = (o11) obj3;
                int[] iArr = (int[]) obj2;
                Long l = (Long) obj;
                String str2 = LaunchActivity.I1;
                if (o11Var != null) {
                    o11Var.b();
                }
                if ((l != null ? rd7.w1(launchActivity.S).f2(l.longValue()) : null) != null) {
                    h05 h05Var2 = new h05(launchActivity, iArr[0], l.longValue(), null, null);
                    if (z) {
                        h05Var2.o2 = true;
                        h05Var2.S1.O(false);
                    }
                    h05Var2.show();
                    break;
                } else {
                    e R = LaunchActivity.R();
                    if (R != null && (R instanceof ku1)) {
                        ((ku1) R).gc();
                        break;
                    }
                }
                break;
            case 2:
                f88 f88Var = (f88) obj4;
                a69 a69Var = (a69) obj3;
                View view = (View) obj2;
                Long l2 = (Long) obj;
                f98 f98Var = f88Var.a;
                if (!z || a69Var.f == null) {
                    w59Var = new w59(view.getContext(), null, f98Var.J1, null, view, f98Var.getMeasuredWidth() / 2.0f, f98Var.getMeasuredHeight() / 2.0f, a69Var, f98Var.g2, 2, true);
                    a69Var = a69Var;
                } else {
                    try {
                        f98Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    w59Var = new w59(view.getContext(), null, f98Var.J1, null, view, f98Var.getMeasuredWidth() / 2.0f, f98Var.getMeasuredHeight() / 2.0f, a69Var, f98Var.g2, 0, true);
                }
                w59.B = w59Var;
                t59 t59Var = w59Var.i;
                t59Var.setTag(R.id.parent_tag, 1);
                f98Var.addView(t59Var);
                e98 e98Var = f98Var.s1;
                w59Var.s = true;
                w59Var.y = System.currentTimeMillis();
                String str3 = a69Var.f;
                int i3 = f98Var.g2;
                if (str3 != null) {
                    dsbVar = ut6.e0(i3).W(a69Var.f);
                    s6a a = s6a.a(f98Var.f1, a69Var.f);
                    a.H = e98Var.a;
                    a.S = l2.longValue();
                    u6a.B(f98Var.g2).q0(a);
                } else {
                    dsb e = en.e(i3, a69Var.g);
                    String W = n57.W(e, null, null);
                    if (W == null) {
                        if (f98Var.J1.getReactionsWindow() != null) {
                            f98Var.J1.getReactionsWindow().e();
                        }
                        f98Var.c0();
                        break;
                    } else {
                        s6a a2 = s6a.a(f98Var.f1, W);
                        a2.w = new ArrayList();
                        fdc fdcVar = new fdc();
                        fdcVar.document_id = a69Var.g;
                        fdcVar.offset = 0;
                        fdcVar.length = W.length();
                        a2.w.add(fdcVar);
                        a2.H = e98Var.a;
                        a2.S = l2.longValue();
                        u6a.B(f98Var.g2).q0(a2);
                        dsbVar = e;
                    }
                }
                if (l2.longValue() <= 0) {
                    w31 r = new d41(f98Var.G0, f98Var.f0).r(dsbVar, md6.M0(2131745920, null), md6.M0(2131742899, null), new xp7(f88Var, (byte) 23));
                    r.j = 5000;
                    r.j();
                }
                if (f98Var.J1.getReactionsWindow() != null) {
                    f98Var.J1.getReactionsWindow().e();
                }
                f98Var.c0();
                break;
            default:
                i0d i0dVar = (i0d) obj3;
                e53 e53Var = (e53) obj2;
                f98 f98Var2 = ((a98) obj4).x;
                m88 m88Var = f98Var2.G0;
                if (((Boolean) obj).booleanValue()) {
                    i0dVar.pinned = z;
                    boolean z2 = f98Var2.g1;
                    i = R.raw.chats_archived;
                    int i4 = R.raw.contact_check;
                    if (z2) {
                        d41 d41Var2 = new d41(m88Var, e53Var);
                        if (z) {
                            str = md6.M0(2131743943, null);
                        } else {
                            String M0 = md6.M0(2131744110, null);
                            i4 = R.raw.chats_archived;
                            str = M0;
                        }
                        d41Var2.Q(i4, 36, str).j();
                        break;
                    } else if (z) {
                        new d41(m88Var, e53Var).I(R.raw.contact_check, md6.M0(2131743945, null), md6.M0(2131743944, null)).j();
                        break;
                    } else {
                        d41Var = new d41(m88Var, e53Var);
                        i2 = 2131743806;
                    }
                } else {
                    d41Var = new d41(m88Var, e53Var);
                    i = R.raw.error;
                    i2 = 2131743230;
                }
                sr2.u(null, i2, d41Var, i, 36);
                break;
        }
    }

    public /* synthetic */ jv1(a98 a98Var, i0d i0dVar, boolean z, e53 e53Var) {
        this.a = (byte) 3;
        this.c = a98Var;
        this.d = i0dVar;
        this.b = z;
        this.e = e53Var;
    }

    public /* synthetic */ jv1(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }
}
