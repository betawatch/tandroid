// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class e00 implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ e00(rd7 rd7Var, long j, ar0 ar0Var) {
        this.a = (byte) 4;
        this.c = rd7Var;
        this.b = j;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        long j = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                o00 o00Var = (o00) obj3;
                Boolean bool = (Boolean) obj;
                String str = (String) obj2;
                FrameLayout frameLayout = o00Var.e2;
                o00Var.U1.setLoading(false);
                o00Var.t2 = false;
                if (bool != null) {
                    boolean z = j > 0;
                    s31 s31Var = new s31(o00Var.getContext(), o00Var.K0);
                    s31Var.a.setImageResource(R.drawable.filled_gift_sell_24);
                    String M0 = md6.M0(z ? 2131750187 : 2131750186, null);
                    TextView textView = s31Var.b;
                    textView.setText(M0);
                    textView.setSingleLine(true);
                    textView.setTextSize(1, 15.0f);
                    textView.setMaxLines(1);
                    textView.setTypeface(pm.o());
                    String a0 = md6.a0(null, null, 2131750222, Integer.valueOf(o00Var.f2.d.gifts_per_round));
                    TextView textView2 = s31Var.c;
                    textView2.setText(a0);
                    textView2.setSingleLine(false);
                    textView2.setMaxLines(5);
                    o00Var.Y0();
                    w31.f(frameLayout, s31Var, 2750).j();
                    nva.v(o00Var.a, false).n(null, false, true);
                }
                if (str != null) {
                    o00Var.Y0();
                    new d41(frameLayout, o00Var.K0).Q(R.raw.error, 36, md6.a0(null, null, 2131743229, str)).j();
                    break;
                }
                break;
            case 1:
                e eVar = (e) obj3;
                bvb bvbVar = (bvb) obj2;
                if (bvbVar == null) {
                    noh.d(1, -j, eVar);
                    break;
                } else if (!TextUtils.equals("COMMUNITY_REQUEST_CREATED", bvbVar.text)) {
                    d41.b0(eVar).f0(bvbVar, false);
                    break;
                } else {
                    noh.d(2, -j, eVar);
                    break;
                }
            case 2:
                xw4 xw4Var = (xw4) obj3;
                erd erdVar = (erd) obj;
                LongSparseArray longSparseArray = xw4Var.e;
                if (erdVar != null) {
                    xw4Var.getMessagesController().o4(erdVar.users, false);
                    xw4Var.getMessagesController().h4(erdVar.chats, false);
                    Boolean bool2 = Boolean.FALSE;
                    long j2 = this.b;
                    if (!((Boolean) longSparseArray.get(j2, bool2)).booleanValue()) {
                        longSparseArray.put(j2, Boolean.TRUE);
                        xw4Var.j(j2, new rbf((Object) xw4Var, j2, (TLObject) erdVar, (byte) 3));
                        break;
                    } else {
                        xw4Var.f(j2, erdVar);
                        break;
                    }
                }
                break;
            case 3:
                LaunchActivity launchActivity = (LaunchActivity) obj3;
                Long l = (Long) obj2;
                String str2 = LaunchActivity.I1;
                if ("paid".equals((String) obj) && l.longValue() != 0) {
                    pm.h3(new ge2((Object) launchActivity, (Object) l, this.b, (byte) 28));
                    break;
                }
                break;
            default:
                rd7 rd7Var = (rd7) obj3;
                if (((TLEnumObject) obj) != null) {
                    rd7Var.h3(0, j, true);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ e00(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
