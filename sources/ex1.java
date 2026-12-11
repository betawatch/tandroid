// default package

import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ex1 implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ex1(cd8 cd8Var, boolean z, sc9 sc9Var, View view) {
        this.a = (byte) 2;
        this.c = cd8Var;
        this.b = z;
        this.d = sc9Var;
        this.e = view;
    }

    @Override // xkc
    public final void a(Object obj) {
        oc9 oc9Var;
        TLRPC.Document document;
        m41 m41Var;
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
                int i3 = ChatActivityEnterView.W7;
                ((ce) obj3).dismiss();
                a35 a35Var = new a35(chatActivityEnterView.getContext(), chatActivityEnterView.R, ((TLRPC.User) obj2).id, xo0.d(xo0.c(1, (List) obj)), null);
                a35Var.V0(z);
                a35Var.show();
                break;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                u11 u11Var = (u11) obj3;
                int[] iArr = (int[]) obj2;
                Long l = (Long) obj;
                String str2 = LaunchActivity.D1;
                if (u11Var != null) {
                    u11Var.b();
                }
                if ((l != null ? li7.s1(launchActivity.P).b2(l.longValue()) : null) != null) {
                    a35 a35Var2 = new a35(launchActivity, iArr[0], l.longValue(), null, null);
                    if (z) {
                        a35Var2.l2 = true;
                        a35Var2.P1.O(false);
                    }
                    a35Var2.show();
                    break;
                } else {
                    e Q = LaunchActivity.Q();
                    if (Q != null && (Q instanceof hw1)) {
                        ((hw1) Q).Sb();
                        break;
                    }
                }
                break;
            case 2:
                cd8 cd8Var = (cd8) obj4;
                sc9 sc9Var = (sc9) obj3;
                View view = (View) obj2;
                Long l2 = (Long) obj;
                zd8 zd8Var = cd8Var.a;
                if (!z || sc9Var.f == null) {
                    oc9Var = new oc9(view.getContext(), null, zd8Var.F1, null, view, zd8Var.getMeasuredWidth() / 2.0f, zd8Var.getMeasuredHeight() / 2.0f, sc9Var, zd8Var.c2, 2, true);
                    sc9Var = sc9Var;
                } else {
                    try {
                        zd8Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    oc9Var = new oc9(view.getContext(), null, zd8Var.F1, null, view, zd8Var.getMeasuredWidth() / 2.0f, zd8Var.getMeasuredHeight() / 2.0f, sc9Var, zd8Var.c2, 0, true);
                }
                oc9.B = oc9Var;
                lc9 lc9Var = oc9Var.i;
                lc9Var.setTag(R.id.parent_tag, 1);
                zd8Var.addView(lc9Var);
                yd8 yd8Var = zd8Var.o1;
                oc9Var.s = true;
                oc9Var.y = System.currentTimeMillis();
                String str3 = sc9Var.f;
                int i4 = zd8Var.c2;
                if (str3 != null) {
                    document = rx6.d0(i4).V(sc9Var.f);
                    gfa a = gfa.a(zd8Var.b1, sc9Var.f);
                    a.H = yd8Var.a;
                    a.Q = l2.longValue();
                    ifa.B(zd8Var.c2).q0(a);
                } else {
                    TLRPC.Document e = pm.e(i4, sc9Var.g);
                    String V = ca7.V(e, null, null);
                    if (V == null) {
                        if (zd8Var.F1.getReactionsWindow() != null) {
                            zd8Var.F1.getReactionsWindow().e();
                        }
                        zd8Var.c0();
                        break;
                    } else {
                        gfa a2 = gfa.a(zd8Var.b1, V);
                        a2.w = new ArrayList();
                        TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
                        tL_messageEntityCustomEmoji.document_id = sc9Var.g;
                        tL_messageEntityCustomEmoji.offset = 0;
                        tL_messageEntityCustomEmoji.length = V.length();
                        a2.w.add(tL_messageEntityCustomEmoji);
                        a2.H = yd8Var.a;
                        a2.Q = l2.longValue();
                        ifa.B(zd8Var.c2).q0(a2);
                        document = e;
                    }
                }
                if (l2.longValue() <= 0) {
                    e41 r = new m41(zd8Var.C0, zd8Var.b0).r(document, jh6.M0(2131746047, null), jh6.M0(2131743123, null), new w48(cd8Var, (byte) 13));
                    r.j = 5000;
                    r.j();
                }
                if (zd8Var.F1.getReactionsWindow() != null) {
                    zd8Var.F1.getReactionsWindow().e();
                }
                zd8Var.c0();
                break;
            default:
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                e83 e83Var = (e83) obj2;
                zd8 zd8Var2 = ((ud8) obj4).x;
                fd8 fd8Var = zd8Var2.C0;
                if (((Boolean) obj).booleanValue()) {
                    storyItem.pinned = z;
                    boolean z2 = zd8Var2.c1;
                    i = R.raw.chats_archived;
                    int i5 = R.raw.contact_check;
                    if (z2) {
                        m41 m41Var2 = new m41(fd8Var, e83Var);
                        if (z) {
                            str = jh6.M0(2131744155, null);
                        } else {
                            String M0 = jh6.M0(2131744303, null);
                            i5 = R.raw.chats_archived;
                            str = M0;
                        }
                        m41Var2.Q(i5, 36, str).j();
                        break;
                    } else if (z) {
                        new m41(fd8Var, e83Var).I(R.raw.contact_check, jh6.M0(2131744157, null), jh6.M0(2131744156, null)).j();
                        break;
                    } else {
                        m41Var = new m41(fd8Var, e83Var);
                        i2 = 2131744027;
                    }
                } else {
                    m41Var = new m41(fd8Var, e83Var);
                    i = R.raw.error;
                    i2 = 2131743453;
                }
                ku2.u(null, i2, m41Var, i, 36);
                break;
        }
    }

    public /* synthetic */ ex1(ud8 ud8Var, TL_stories.StoryItem storyItem, boolean z, e83 e83Var) {
        this.a = (byte) 3;
        this.c = ud8Var;
        this.d = storyItem;
        this.b = z;
        this.e = e83Var;
    }

    public /* synthetic */ ex1(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }
}
