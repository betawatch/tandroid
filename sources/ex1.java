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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ex1 implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ex1(ie8 ie8Var, boolean z, yd9 yd9Var, View view) {
        this.a = (byte) 2;
        this.c = ie8Var;
        this.b = z;
        this.d = yd9Var;
        this.e = view;
    }

    @Override // zmc
    public final void a(Object obj) {
        ud9 ud9Var;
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
                q35 q35Var = new q35(chatActivityEnterView.getContext(), chatActivityEnterView.R, ((TLRPC.User) obj2).id, xo0.d(xo0.c(1, (List) obj)), null);
                q35Var.V0(z);
                q35Var.show();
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
                if ((l != null ? mj7.s1(launchActivity.P).b2(l.longValue()) : null) != null) {
                    q35 q35Var2 = new q35(launchActivity, iArr[0], l.longValue(), null, null);
                    if (z) {
                        q35Var2.l2 = true;
                        q35Var2.P1.O(false);
                    }
                    q35Var2.show();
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
                ie8 ie8Var = (ie8) obj4;
                yd9 yd9Var = (yd9) obj3;
                View view = (View) obj2;
                Long l2 = (Long) obj;
                ff8 ff8Var = ie8Var.a;
                if (!z || yd9Var.f == null) {
                    ud9Var = new ud9(view.getContext(), null, ff8Var.G1, null, view, ff8Var.getMeasuredWidth() / 2.0f, ff8Var.getMeasuredHeight() / 2.0f, yd9Var, ff8Var.d2, 2, true);
                    yd9Var = yd9Var;
                } else {
                    try {
                        ff8Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ud9Var = new ud9(view.getContext(), null, ff8Var.G1, null, view, ff8Var.getMeasuredWidth() / 2.0f, ff8Var.getMeasuredHeight() / 2.0f, yd9Var, ff8Var.d2, 0, true);
                }
                ud9.B = ud9Var;
                rd9 rd9Var = ud9Var.i;
                rd9Var.setTag(R.id.parent_tag, 1);
                ff8Var.addView(rd9Var);
                ef8 ef8Var = ff8Var.p1;
                ud9Var.s = true;
                ud9Var.y = System.currentTimeMillis();
                String str3 = yd9Var.f;
                int i4 = ff8Var.d2;
                if (str3 != null) {
                    document = qy6.d0(i4).V(yd9Var.f);
                    pga a = pga.a(ff8Var.c1, yd9Var.f);
                    a.H = ef8Var.a;
                    a.S = l2.longValue();
                    rga.B(ff8Var.d2).q0(a);
                } else {
                    TLRPC.Document e = qm.e(i4, yd9Var.g);
                    String V = bb7.V(e, null, null);
                    if (V == null) {
                        if (ff8Var.G1.getReactionsWindow() != null) {
                            ff8Var.G1.getReactionsWindow().e();
                        }
                        ff8Var.c0();
                        break;
                    } else {
                        pga a2 = pga.a(ff8Var.c1, V);
                        a2.w = new ArrayList();
                        TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
                        tL_messageEntityCustomEmoji.document_id = yd9Var.g;
                        tL_messageEntityCustomEmoji.offset = 0;
                        tL_messageEntityCustomEmoji.length = V.length();
                        a2.w.add(tL_messageEntityCustomEmoji);
                        a2.H = ef8Var.a;
                        a2.S = l2.longValue();
                        rga.B(ff8Var.d2).q0(a2);
                        document = e;
                    }
                }
                if (l2.longValue() <= 0) {
                    e41 r = new m41(ff8Var.D0, ff8Var.c0).r(document, ii6.M0(2131746031, null), ii6.M0(2131743107, null), new j38(ie8Var, (byte) 15));
                    r.j = 5000;
                    r.j();
                }
                if (ff8Var.G1.getReactionsWindow() != null) {
                    ff8Var.G1.getReactionsWindow().e();
                }
                ff8Var.c0();
                break;
            default:
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                s83 s83Var = (s83) obj2;
                ff8 ff8Var2 = ((af8) obj4).x;
                le8 le8Var = ff8Var2.D0;
                if (((Boolean) obj).booleanValue()) {
                    storyItem.pinned = z;
                    boolean z2 = ff8Var2.d1;
                    i = R.raw.chats_archived;
                    int i5 = R.raw.contact_check;
                    if (z2) {
                        m41 m41Var2 = new m41(le8Var, s83Var);
                        if (z) {
                            str = ii6.M0(2131744139, null);
                        } else {
                            String M0 = ii6.M0(2131744287, null);
                            i5 = R.raw.chats_archived;
                            str = M0;
                        }
                        m41Var2.Q(i5, 36, str).j();
                        break;
                    } else if (z) {
                        new m41(le8Var, s83Var).I(R.raw.contact_check, ii6.M0(2131744141, null), ii6.M0(2131744140, null)).j();
                        break;
                    } else {
                        m41Var = new m41(le8Var, s83Var);
                        i2 = 2131744011;
                    }
                } else {
                    m41Var = new m41(le8Var, s83Var);
                    i = R.raw.error;
                    i2 = 2131743437;
                }
                zu2.u(null, i2, m41Var, i, 36);
                break;
        }
    }

    public /* synthetic */ ex1(af8 af8Var, TL_stories.StoryItem storyItem, boolean z, s83 s83Var) {
        this.a = (byte) 3;
        this.c = af8Var;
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
