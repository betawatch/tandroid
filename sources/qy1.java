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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qy1 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ qy1(jl8 jl8Var, boolean z, kl9 kl9Var, View view) {
        this.a = (byte) 2;
        this.c = jl8Var;
        this.b = z;
        this.d = kl9Var;
        this.e = view;
    }

    @Override // ege
    public final void a(Object obj) {
        gl9 gl9Var;
        TLRPC.Document document;
        w51 w51Var;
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
                ((df) obj3).dismiss();
                w85 w85Var = new w85(chatActivityEnterView.getContext(), chatActivityEnterView.U, ((TLRPC.User) obj2).id, jq0.d(jq0.c(1, (List) obj)), null);
                w85Var.W0(z);
                w85Var.show();
                break;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                e31 e31Var = (e31) obj3;
                int[] iArr = (int[]) obj2;
                Long l = (Long) obj;
                String str2 = LaunchActivity.I1;
                if (e31Var != null) {
                    e31Var.b();
                }
                if ((l != null ? wp7.w1(launchActivity.S).f2(l.longValue()) : null) != null) {
                    w85 w85Var2 = new w85(launchActivity, iArr[0], l.longValue(), null, null);
                    if (z) {
                        w85Var2.o2 = true;
                        w85Var2.S1.O(false);
                    }
                    w85Var2.show();
                    break;
                } else {
                    e R = LaunchActivity.R();
                    if (R != null && (R instanceof qx1)) {
                        ((qx1) R).ec();
                        break;
                    }
                }
                break;
            case 2:
                jl8 jl8Var = (jl8) obj4;
                kl9 kl9Var = (kl9) obj3;
                View view = (View) obj2;
                Long l2 = (Long) obj;
                fm8 fm8Var = jl8Var.a;
                if (!z || kl9Var.f == null) {
                    gl9Var = new gl9(view.getContext(), null, fm8Var.J1, null, view, fm8Var.getMeasuredWidth() / 2.0f, fm8Var.getMeasuredHeight() / 2.0f, kl9Var, fm8Var.g2, 2, true);
                    kl9Var = kl9Var;
                } else {
                    try {
                        fm8Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    gl9Var = new gl9(view.getContext(), null, fm8Var.J1, null, view, fm8Var.getMeasuredWidth() / 2.0f, fm8Var.getMeasuredHeight() / 2.0f, kl9Var, fm8Var.g2, 0, true);
                }
                gl9.B = gl9Var;
                dl9 dl9Var = gl9Var.i;
                dl9Var.setTag(R.id.parent_tag, 1);
                fm8Var.addView(dl9Var);
                em8 em8Var = fm8Var.s1;
                gl9Var.s = true;
                gl9Var.y = System.currentTimeMillis();
                String str3 = kl9Var.f;
                int i3 = fm8Var.g2;
                if (str3 != null) {
                    document = c57.e0(i3).W(kl9Var.f);
                    voa a = voa.a(fm8Var.f1, kl9Var.f);
                    a.H = em8Var.a;
                    a.S = l2.longValue();
                    xoa.B(fm8Var.g2).q0(a);
                } else {
                    TLRPC.Document e = pn.e(i3, kl9Var.g);
                    String W = hh7.W(e, null, null);
                    if (W == null) {
                        if (fm8Var.J1.getReactionsWindow() != null) {
                            fm8Var.J1.getReactionsWindow().e();
                        }
                        fm8Var.c0();
                        break;
                    } else {
                        voa a2 = voa.a(fm8Var.f1, W);
                        a2.w = new ArrayList();
                        TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
                        tL_messageEntityCustomEmoji.document_id = kl9Var.g;
                        tL_messageEntityCustomEmoji.offset = 0;
                        tL_messageEntityCustomEmoji.length = W.length();
                        a2.w.add(tL_messageEntityCustomEmoji);
                        a2.H = em8Var.a;
                        a2.S = l2.longValue();
                        xoa.B(fm8Var.g2).q0(a2);
                        document = e;
                    }
                }
                if (l2.longValue() <= 0) {
                    p51 r = new w51(fm8Var.G0, fm8Var.f0).r(document, oo6.M0(2131745953, null), oo6.M0(2131742998, null), new e28(jl8Var, (byte) 23));
                    r.j = 5000;
                    r.j();
                }
                if (fm8Var.J1.getReactionsWindow() != null) {
                    fm8Var.J1.getReactionsWindow().e();
                }
                fm8Var.c0();
                break;
            default:
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                ta3 ta3Var = (ta3) obj2;
                fm8 fm8Var2 = ((am8) obj4).x;
                ml8 ml8Var = fm8Var2.G0;
                if (((Boolean) obj).booleanValue()) {
                    storyItem.pinned = z;
                    boolean z2 = fm8Var2.g1;
                    i = R.raw.chats_archived;
                    int i4 = R.raw.contact_check;
                    if (z2) {
                        w51 w51Var2 = new w51(ml8Var, ta3Var);
                        if (z) {
                            str = oo6.M0(2131744032, null);
                        } else {
                            String M0 = oo6.M0(2131744180, null);
                            i4 = R.raw.chats_archived;
                            str = M0;
                        }
                        w51Var2.Q(i4, 36, str).j();
                        break;
                    } else if (z) {
                        new w51(ml8Var, ta3Var).I(R.raw.contact_check, oo6.M0(2131744034, null), oo6.M0(2131744033, null)).j();
                        break;
                    } else {
                        w51Var = new w51(ml8Var, ta3Var);
                        i2 = 2131743904;
                    }
                } else {
                    w51Var = new w51(ml8Var, ta3Var);
                    i = R.raw.error;
                    i2 = 2131743328;
                }
                rw2.v(null, i2, w51Var, i, 36);
                break;
        }
    }

    public /* synthetic */ qy1(am8 am8Var, TL_stories.StoryItem storyItem, boolean z, ta3 ta3Var) {
        this.a = (byte) 3;
        this.c = am8Var;
        this.d = storyItem;
        this.b = z;
        this.e = ta3Var;
    }

    public /* synthetic */ qy1(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }
}
