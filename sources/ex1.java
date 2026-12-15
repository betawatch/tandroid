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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ex1 implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ex1(ke8 ke8Var, boolean z, ae9 ae9Var, View view) {
        this.a = (byte) 2;
        this.c = ke8Var;
        this.b = z;
        this.d = ae9Var;
        this.e = view;
    }

    @Override // cnc
    public final void a(Object obj) {
        wd9 wd9Var;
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
                int i3 = ChatActivityEnterView.U7;
                ((de) obj3).dismiss();
                s35 s35Var = new s35(chatActivityEnterView.getContext(), chatActivityEnterView.R, ((TLRPC.User) obj2).id, xo0.d(xo0.c(1, (List) obj)), null);
                s35Var.V0(z);
                s35Var.show();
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
                if ((l != null ? oj7.s1(launchActivity.P).b2(l.longValue()) : null) != null) {
                    s35 s35Var2 = new s35(launchActivity, iArr[0], l.longValue(), null, null);
                    if (z) {
                        s35Var2.l2 = true;
                        s35Var2.P1.O(false);
                    }
                    s35Var2.show();
                    break;
                } else {
                    e Q = LaunchActivity.Q();
                    if (Q != null && (Q instanceof gw1)) {
                        ((gw1) Q).Pb();
                        break;
                    }
                }
                break;
            case 2:
                ke8 ke8Var = (ke8) obj4;
                ae9 ae9Var = (ae9) obj3;
                View view = (View) obj2;
                Long l2 = (Long) obj;
                hf8 hf8Var = ke8Var.a;
                if (!z || ae9Var.f == null) {
                    wd9Var = new wd9(view.getContext(), null, hf8Var.G1, null, view, hf8Var.getMeasuredWidth() / 2.0f, hf8Var.getMeasuredHeight() / 2.0f, ae9Var, hf8Var.d2, 2, true);
                    ae9Var = ae9Var;
                } else {
                    try {
                        hf8Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    wd9Var = new wd9(view.getContext(), null, hf8Var.G1, null, view, hf8Var.getMeasuredWidth() / 2.0f, hf8Var.getMeasuredHeight() / 2.0f, ae9Var, hf8Var.d2, 0, true);
                }
                wd9.B = wd9Var;
                td9 td9Var = wd9Var.i;
                td9Var.setTag(R.id.parent_tag, 1);
                hf8Var.addView(td9Var);
                gf8 gf8Var = hf8Var.p1;
                wd9Var.s = true;
                wd9Var.y = System.currentTimeMillis();
                String str3 = ae9Var.f;
                int i4 = hf8Var.d2;
                if (str3 != null) {
                    document = sy6.d0(i4).V(ae9Var.f);
                    rga a = rga.a(hf8Var.c1, ae9Var.f);
                    a.H = gf8Var.a;
                    a.S = l2.longValue();
                    tga.B(hf8Var.d2).q0(a);
                } else {
                    TLRPC.Document e = qm.e(i4, ae9Var.g);
                    String V = db7.V(e, null, null);
                    if (V == null) {
                        if (hf8Var.G1.getReactionsWindow() != null) {
                            hf8Var.G1.getReactionsWindow().e();
                        }
                        hf8Var.c0();
                        break;
                    } else {
                        rga a2 = rga.a(hf8Var.c1, V);
                        a2.w = new ArrayList();
                        TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
                        tL_messageEntityCustomEmoji.document_id = ae9Var.g;
                        tL_messageEntityCustomEmoji.offset = 0;
                        tL_messageEntityCustomEmoji.length = V.length();
                        a2.w.add(tL_messageEntityCustomEmoji);
                        a2.H = gf8Var.a;
                        a2.S = l2.longValue();
                        tga.B(hf8Var.d2).q0(a2);
                        document = e;
                    }
                }
                if (l2.longValue() <= 0) {
                    e41 r = new m41(hf8Var.D0, hf8Var.c0).r(document, ki6.M0(2131746031, null), ki6.M0(2131743107, null), new j28(ke8Var, (byte) 16));
                    r.j = 5000;
                    r.j();
                }
                if (hf8Var.G1.getReactionsWindow() != null) {
                    hf8Var.G1.getReactionsWindow().e();
                }
                hf8Var.c0();
                break;
            default:
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                s83 s83Var = (s83) obj2;
                hf8 hf8Var2 = ((cf8) obj4).x;
                ne8 ne8Var = hf8Var2.D0;
                if (((Boolean) obj).booleanValue()) {
                    storyItem.pinned = z;
                    boolean z2 = hf8Var2.d1;
                    i = R.raw.chats_archived;
                    int i5 = R.raw.contact_check;
                    if (z2) {
                        m41 m41Var2 = new m41(ne8Var, s83Var);
                        if (z) {
                            str = ki6.M0(2131744139, null);
                        } else {
                            String M0 = ki6.M0(2131744287, null);
                            i5 = R.raw.chats_archived;
                            str = M0;
                        }
                        m41Var2.Q(i5, 36, str).j();
                        break;
                    } else if (z) {
                        new m41(ne8Var, s83Var).I(R.raw.contact_check, ki6.M0(2131744141, null), ki6.M0(2131744140, null)).j();
                        break;
                    } else {
                        m41Var = new m41(ne8Var, s83Var);
                        i2 = 2131744011;
                    }
                } else {
                    m41Var = new m41(ne8Var, s83Var);
                    i = R.raw.error;
                    i2 = 2131743437;
                }
                zu2.u(null, i2, m41Var, i, 36);
                break;
        }
    }

    public /* synthetic */ ex1(cf8 cf8Var, TL_stories.StoryItem storyItem, boolean z, s83 s83Var) {
        this.a = (byte) 3;
        this.c = cf8Var;
        this.d = storyItem;
        this.b = z;
        this.e = s83Var;
    }

    public /* synthetic */ ex1(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }
}
