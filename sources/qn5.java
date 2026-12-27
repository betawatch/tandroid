// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Collection;
import j$.util.function.Predicate$-CC;
import j$.util.stream.Collectors;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class qn5 {
    public static void a(df dfVar, e31 e31Var, TLObject tLObject, final int i, Activity activity, TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug, TLRPC.TL_error tL_error) {
        ConferenceCall conferenceCall;
        TLRPC.GroupCall groupCall;
        LaunchActivity launchActivity;
        if (dfVar != null) {
            dfVar.dismiss();
        }
        if (e31Var != null) {
            e31Var.b();
        }
        if (!(tLObject instanceof TL_phone.groupCall)) {
            if (tL_error != null) {
                if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                    e T = LaunchActivity.T();
                    if (T != null) {
                        rw2.v(null, 2131748540, w51.b0(T), R.raw.error, 36);
                        return;
                    }
                    return;
                }
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    w51.b0(T2).g0(tL_error, false);
                    return;
                }
                return;
            }
            return;
        }
        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
        wp7.w1(i).q4(groupcall.users, false);
        wp7.w1(i).j4(groupcall.chats, false);
        if (VoIPService.getSharedInstance() != null && (conferenceCall = VoIPService.getSharedInstance().conference) != null && (groupCall = conferenceCall.groupCall) != null && groupcall.call.id == groupCall.id && (launchActivity = LaunchActivity.N1) != null) {
            nl5.O0(launchActivity, k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
            return;
        }
        ArrayList<TLRPC.GroupCallParticipant> arrayList = groupcall.participants;
        ta3 ta3Var = new ta3();
        d01 d01Var = new d01(1, (bqd) ta3Var, (Context) activity, false);
        d01Var.D();
        LinearLayout m = jl4.m(activity, 1);
        m.setPadding(an.M(14.0f), 0, an.M(14.0f), an.M(8.0f));
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = an.M(80.0f);
        int i2 = fqd.xi;
        ShapeDrawable I = fqd.I(M, fqd.u0(i2, ta3Var));
        drd M2 = hrd.M(i2);
        frameLayout.setBackground(I);
        hrd.j(frameLayout, I, M2, null, ta3Var);
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(R.drawable.filled_calls_users);
        frameLayout.addView(imageView, hyg.e(56, 56, 17));
        m.addView(frameLayout, hyg.t(80, 80, 1, 2, 21, 2, 13));
        int i3 = fqd.A6;
        nj6 a = q7h.a(activity, 20.0f, i3, true, ta3Var);
        a.setText(oo6.M0(2131749104, null));
        a.setGravity(17);
        m.addView(a, hyg.t(-1, -2, 1, 2, 0, 2, 4));
        List list = (List) Collection.-EL.stream(arrayList).map(new k20((byte) 9)).filter(new Predicate() { // from class: pn5
            public final /* synthetic */ Predicate and(Predicate predicate) {
                return Predicate$-CC.$default$and(this, predicate);
            }

            public final /* synthetic */ Predicate negate() {
                return Predicate$-CC.$default$negate(this);
            }

            public final /* synthetic */ Predicate or(Predicate predicate) {
                return Predicate$-CC.$default$or(this, predicate);
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                Long l = (Long) obj;
                return (l.longValue() == aee.h(i).e() || l.longValue() == 0) ? false : true;
            }
        }).collect(Collectors.toList());
        boolean isEmpty = list.isEmpty();
        nj6 a2 = q7h.a(activity, 14.0f, i3, false, ta3Var);
        a2.setText(an.X2(oo6.M0(2131749110, null)));
        a2.setGravity(17);
        a2.setMaxWidth(ls5.a(a2.getText(), a2.getPaint()));
        m.addView(a2, hyg.t(-1, -2, 1, 2, 0, 2, 23));
        if (!isEmpty) {
            View view = new View(activity);
            view.setBackgroundColor(-14012362);
            m.addView(view, hyg.n(0.66f, -1, 7, 0, 0, 0, 0));
            bf0 bf0Var = new bf0(activity, false);
            bf0Var.setCentered(true);
            bf0Var.setSize(an.M(38.0f));
            int min = Math.min(3, list.size());
            bf0Var.setCount(min);
            for (int i4 = 0; i4 < min; i4++) {
                bf0Var.b(i4, i, wp7.w1(i).b2((Long) list.get(i4)));
            }
            bf0Var.a(false);
            m.addView(bf0Var, hyg.k(2.0f, 11.0f, 5.0f, 0.0f, -1, 58));
            nj6 a3 = q7h.a(activity, 14.0f, fqd.A6, false, ta3Var);
            a3.setGravity(17);
            if (list.size() == 1) {
                a3.setText(an.X2(oo6.a0(null, null, 2131749106, cm3.r(i, ((Long) list.get(0)).longValue()))));
            } else if (list.size() == 2) {
                a3.setText(an.X2(oo6.a0(null, null, 2131749105, cm3.r(i, ((Long) list.get(0)).longValue()), cm3.r(i, ((Long) list.get(1)).longValue()))));
            } else {
                a3.setText(an.X2(oo6.K("GroupCallLinkText2Many", arrayList.size() - 2, ',', cm3.r(i, ((Long) list.get(0)).longValue()), cm3.r(i, ((Long) list.get(1)).longValue()))));
            }
            a3.setMaxWidth(ls5.a(a3.getText(), a3.getPaint()));
            m.addView(a3, hyg.t(-1, -2, 1, 2, 0, 2, 25));
        }
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(an.M(12.0f), an.M(8.0f), an.M(12.0f), an.M(8.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i5 = fqd.c6;
        f3a W = fqd.W(fqd.u0(i5, ta3Var), 20, 20);
        drd M3 = hrd.M(i5);
        linearLayout.setBackground(W);
        hrd.j(linearLayout, W, null, M3, ta3Var);
        vk2 vk2Var = new vk2(24, ta3Var, activity);
        vk2Var.b(fqd.b7, fqd.d7, fqd.e7);
        vk2Var.setDrawUnchecked(true);
        vk2Var.a(wp7.g1().getBoolean("callmiconstart", true), false);
        vk2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(vk2Var, hyg.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(activity);
        hrd.X(textView, fqd.d5, ta3Var);
        rw2.q(14.0f, 1, 2131749111, textView, null);
        linearLayout.addView(textView, hyg.t(-2, -2, 16, 9, 0, 0, 0));
        m.addView(linearLayout, hyg.t(-2, 38, 1, 0, 4, 0, 12));
        y4h.b(linearLayout, 0.025f, 1.5f);
        linearLayout.setOnClickListener(new s75(vk2Var, (byte) 7));
        y71 y71Var = new y71(ta3Var, activity, true);
        y71Var.setRoundRadius(24);
        y71Var.i(oo6.M0(2131749112, null), false, true);
        m.addView(y71Var, hyg.k(2.0f, 0.0f, 2.0f, 0.0f, -1, 48));
        d01Var.Q = m;
        y71Var.setOnClickListener(new lg2(d01Var, activity, vk2Var, i, tL_inputGroupCallSlug, (byte) 2));
        d01Var.D();
        d01Var.show();
    }

    public static void b(Activity activity, int i, String str, e31 e31Var) {
        df dfVar;
        ConferenceCall conferenceCall;
        LaunchActivity launchActivity;
        TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = new TLRPC.TL_inputGroupCallSlug();
        tL_inputGroupCallSlug.slug = str;
        if (VoIPService.getSharedInstance() != null && (conferenceCall = VoIPService.getSharedInstance().conference) != null) {
            TLRPC.InputGroupCall inputGroupCall = conferenceCall.inputGroupCall;
            if ((inputGroupCall instanceof TLRPC.TL_inputGroupCallSlug) && TextUtils.equals(inputGroupCall.slug, tL_inputGroupCallSlug.slug) && (launchActivity = LaunchActivity.N1) != null) {
                nl5.O0(launchActivity, k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                return;
            }
        }
        if (e31Var == null) {
            df dfVar2 = new df(3, null, activity);
            dfVar2.r(300L);
            dfVar = dfVar2;
        } else {
            dfVar = null;
        }
        qed qedVar = new qed();
        qedVar.call = tL_inputGroupCallSlug;
        qedVar.limit = 10;
        int sendRequest = ConnectionsManager.getInstance(i).sendRequest(qedVar, new vw0((KeyEvent.Callback) dfVar, (Object) e31Var, i, (Object) activity, (Object) tL_inputGroupCallSlug, (byte) 4));
        if (e31Var != null) {
            e31Var.b = new ux2(i, sendRequest, (byte) 4);
            e31Var.d();
        }
    }
}
