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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ry1 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ry1(jm8 jm8Var, boolean z, jm9 jm9Var, View view) {
        this.a = (byte) 2;
        this.c = jm8Var;
        this.b = z;
        this.d = jm9Var;
        this.e = view;
    }

    @Override // qhe
    public final void a(Object obj) {
        fm9 fm9Var;
        TLRPC.Document document;
        x51 x51Var;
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
                x85 x85Var = new x85(chatActivityEnterView.getContext(), chatActivityEnterView.U, ((TLRPC.User) obj2).id, jq0.d(jq0.c(1, (List) obj)), null);
                x85Var.W0(z);
                x85Var.show();
                break;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                f31 f31Var = (f31) obj3;
                int[] iArr = (int[]) obj2;
                Long l = (Long) obj;
                String str2 = LaunchActivity.I1;
                if (f31Var != null) {
                    f31Var.b();
                }
                if ((l != null ? kq7.w1(launchActivity.S).f2(l.longValue()) : null) != null) {
                    x85 x85Var2 = new x85(launchActivity, iArr[0], l.longValue(), null, null);
                    if (z) {
                        x85Var2.o2 = true;
                        x85Var2.S1.O(false);
                    }
                    x85Var2.show();
                    break;
                } else {
                    e R = LaunchActivity.R();
                    if (R != null && (R instanceof rx1)) {
                        ((rx1) R).ec();
                        break;
                    }
                }
                break;
            case 2:
                jm8 jm8Var = (jm8) obj4;
                jm9 jm9Var = (jm9) obj3;
                View view = (View) obj2;
                Long l2 = (Long) obj;
                fn8 fn8Var = jm8Var.a;
                if (!z || jm9Var.f == null) {
                    fm9Var = new fm9(view.getContext(), null, fn8Var.J1, null, view, fn8Var.getMeasuredWidth() / 2.0f, fn8Var.getMeasuredHeight() / 2.0f, jm9Var, fn8Var.g2, 2, true);
                    jm9Var = jm9Var;
                } else {
                    try {
                        fn8Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    fm9Var = new fm9(view.getContext(), null, fn8Var.J1, null, view, fn8Var.getMeasuredWidth() / 2.0f, fn8Var.getMeasuredHeight() / 2.0f, jm9Var, fn8Var.g2, 0, true);
                }
                fm9.B = fm9Var;
                cm9 cm9Var = fm9Var.i;
                cm9Var.setTag(R.id.parent_tag, 1);
                fn8Var.addView(cm9Var);
                en8 en8Var = fn8Var.s1;
                fm9Var.s = true;
                fm9Var.y = System.currentTimeMillis();
                String str3 = jm9Var.f;
                int i3 = fn8Var.g2;
                if (str3 != null) {
                    document = q57.e0(i3).W(jm9Var.f);
                    upa a = upa.a(fn8Var.f1, jm9Var.f);
                    a.H = en8Var.a;
                    a.S = l2.longValue();
                    wpa.B(fn8Var.g2).q0(a);
                } else {
                    TLRPC.Document e = pn.e(i3, jm9Var.g);
                    String W = vh7.W(e, null, null);
                    if (W == null) {
                        if (fn8Var.J1.getReactionsWindow() != null) {
                            fn8Var.J1.getReactionsWindow().e();
                        }
                        fn8Var.c0();
                        break;
                    } else {
                        upa a2 = upa.a(fn8Var.f1, W);
                        a2.w = new ArrayList();
                        TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
                        tL_messageEntityCustomEmoji.document_id = jm9Var.g;
                        tL_messageEntityCustomEmoji.offset = 0;
                        tL_messageEntityCustomEmoji.length = W.length();
                        a2.w.add(tL_messageEntityCustomEmoji);
                        a2.H = en8Var.a;
                        a2.S = l2.longValue();
                        wpa.B(fn8Var.g2).q0(a2);
                        document = e;
                    }
                }
                if (l2.longValue() <= 0) {
                    q51 r = new x51(fn8Var.G0, fn8Var.f0).r(document, qo6.M0(2131745953, null), qo6.M0(2131742998, null), new s28(jm8Var, (byte) 23));
                    r.j = 5000;
                    r.j();
                }
                if (fn8Var.J1.getReactionsWindow() != null) {
                    fn8Var.J1.getReactionsWindow().e();
                }
                fn8Var.c0();
                break;
            default:
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                ua3 ua3Var = (ua3) obj2;
                fn8 fn8Var2 = ((an8) obj4).x;
                mm8 mm8Var = fn8Var2.G0;
                if (((Boolean) obj).booleanValue()) {
                    storyItem.pinned = z;
                    boolean z2 = fn8Var2.g1;
                    i = R.raw.chats_archived;
                    int i4 = R.raw.contact_check;
                    if (z2) {
                        x51 x51Var2 = new x51(mm8Var, ua3Var);
                        if (z) {
                            str = qo6.M0(2131744032, null);
                        } else {
                            String M0 = qo6.M0(2131744180, null);
                            i4 = R.raw.chats_archived;
                            str = M0;
                        }
                        x51Var2.Q(i4, 36, str).j();
                        break;
                    } else if (z) {
                        new x51(mm8Var, ua3Var).I(R.raw.contact_check, qo6.M0(2131744034, null), qo6.M0(2131744033, null)).j();
                        break;
                    } else {
                        x51Var = new x51(mm8Var, ua3Var);
                        i2 = 2131743904;
                    }
                } else {
                    x51Var = new x51(mm8Var, ua3Var);
                    i = R.raw.error;
                    i2 = 2131743328;
                }
                sw2.v(null, i2, x51Var, i, 36);
                break;
        }
    }

    public /* synthetic */ ry1(an8 an8Var, TL_stories.StoryItem storyItem, boolean z, ua3 ua3Var) {
        this.a = (byte) 3;
        this.c = an8Var;
        this.d = storyItem;
        this.b = z;
        this.e = ua3Var;
    }

    public /* synthetic */ ry1(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }
}
