// default package

import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lw1 implements vhc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ lw1(aa8 aa8Var, boolean z, o99 o99Var, View view) {
        this.c = aa8Var;
        this.b = z;
        this.d = o99Var;
        this.e = view;
    }

    @Override // vhc
    public final void a(Object obj) {
        k99 k99Var;
        TLRPC.Document e;
        p31 p31Var;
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
                int i3 = ChatActivityEnterView.X7;
                ((hd) obj3).dismiss();
                m05 m05Var = new m05(chatActivityEnterView.getContext(), chatActivityEnterView.R, ((TLRPC.User) obj2).id, zn0.d(zn0.c(1, (List) obj)), null);
                m05Var.V0(z);
                m05Var.show();
                break;
            case 1:
                aa8 aa8Var = (aa8) obj4;
                o99 o99Var = (o99) obj3;
                View view = (View) obj2;
                Long l = (Long) obj;
                ya8 ya8Var = aa8Var.a;
                if (!z || o99Var.f == null) {
                    k99Var = new k99(view.getContext(), null, ya8Var.V1, null, view, ya8Var.getMeasuredWidth() / 2.0f, ya8Var.getMeasuredHeight() / 2.0f, o99Var, ya8Var.s2, 2, true);
                } else {
                    try {
                        ya8Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    k99Var = new k99(view.getContext(), null, ya8Var.V1, null, view, ya8Var.getMeasuredWidth() / 2.0f, ya8Var.getMeasuredHeight() / 2.0f, o99Var, ya8Var.s2, 0, true);
                }
                k99.B = k99Var;
                h99 h99Var = k99Var.i;
                h99Var.setTag(R.id.parent_tag, 1);
                ya8Var.addView(h99Var);
                xa8 xa8Var = ya8Var.E1;
                k99Var.s = true;
                k99Var.y = System.currentTimeMillis();
                String str2 = o99Var.f;
                int i4 = ya8Var.s2;
                if (str2 != null) {
                    e = nv6.d0(i4).V(o99Var.f);
                    mca a = mca.a(ya8Var.r1, o99Var.f);
                    a.H = xa8Var.a;
                    a.Q = l.longValue();
                    oca.B(ya8Var.s2).q0(a);
                } else {
                    e = vl.e(i4, o99Var.g);
                    String V = z77.V(e, null, null);
                    if (V == null) {
                        if (ya8Var.V1.getReactionsWindow() != null) {
                            ya8Var.V1.getReactionsWindow().e();
                        }
                        ya8Var.i0();
                        break;
                    } else {
                        mca a2 = mca.a(ya8Var.r1, V);
                        a2.w = new ArrayList();
                        TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
                        tL_messageEntityCustomEmoji.document_id = o99Var.g;
                        tL_messageEntityCustomEmoji.offset = 0;
                        tL_messageEntityCustomEmoji.length = V.length();
                        a2.w.add(tL_messageEntityCustomEmoji);
                        a2.H = xa8Var.a;
                        a2.Q = l.longValue();
                        oca.B(ya8Var.s2).q0(a2);
                    }
                }
                if (l.longValue() <= 0) {
                    h31 r = new p31(ya8Var.S0, ya8Var.r0).r(e, ue6.M0(2131746106, null), ue6.M0(2131743194, null), new f58(aa8Var, (byte) 7));
                    r.j = 5000;
                    r.j();
                }
                if (ya8Var.V1.getReactionsWindow() != null) {
                    ya8Var.V1.getReactionsWindow().e();
                }
                ya8Var.i0();
                break;
            default:
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                d73 d73Var = (d73) obj2;
                ya8 ya8Var2 = ((sa8) obj4).x;
                da8 da8Var = ya8Var2.S0;
                if (((Boolean) obj).booleanValue()) {
                    storyItem.pinned = z;
                    boolean z2 = ya8Var2.s1;
                    i = R.raw.chats_archived;
                    int i5 = R.raw.contact_check;
                    if (z2) {
                        p31 p31Var2 = new p31(da8Var, d73Var);
                        if (z) {
                            str = ue6.M0(2131744226, null);
                        } else {
                            String M0 = ue6.M0(2131744374, null);
                            i5 = R.raw.chats_archived;
                            str = M0;
                        }
                        p31Var2.Q(i5, 36, str).j();
                        break;
                    } else if (z) {
                        new p31(da8Var, d73Var).I(R.raw.contact_check, ue6.M0(2131744228, null), ue6.M0(2131744227, null)).j();
                        break;
                    } else {
                        p31Var = new p31(da8Var, d73Var);
                        i2 = 2131744098;
                    }
                } else {
                    p31Var = new p31(da8Var, d73Var);
                    i = R.raw.error;
                    i2 = 2131743524;
                }
                et2.u(null, i2, p31Var, i, 36);
                break;
        }
    }

    public /* synthetic */ lw1(sa8 sa8Var, TL_stories.StoryItem storyItem, boolean z, d73 d73Var) {
        this.c = sa8Var;
        this.d = storyItem;
        this.b = z;
        this.e = d73Var;
    }

    public /* synthetic */ lw1(ChatActivityEnterView chatActivityEnterView, hd hdVar, TLRPC.User user, boolean z) {
        this.c = chatActivityEnterView;
        this.d = hdVar;
        this.e = user;
        this.b = z;
    }
}
