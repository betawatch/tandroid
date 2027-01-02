// default package

import android.graphics.RectF;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class cv1 implements qk, p06, cef {
    public final /* synthetic */ Object a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ fq7 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ cv1(ku1 ku1Var, n57 n57Var, u6a u6aVar, TL_keyboard.KeyboardButtonProto keyboardButtonProto, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
        this.c = u6aVar;
        this.b = z;
        this.d = n57Var;
        this.a = keyboardButtonProto;
        this.e = twoStepVerificationActivity;
        this.f = ku1Var;
    }

    @Override // p06
    public final void a(String str) {
        jlb jlbVar;
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        String[] strArr = (String[]) this.d;
        boolean[] zArr = (boolean[]) this.e;
        String str2 = (String) this.a;
        cv cvVar = (cv) this.f;
        RectF rectF = ProfileActivity.o7;
        strArr[0] = str;
        zArr[0] = str != null && (!str.equals(str2) || str.equals("und")) && ((this.b && !re9.i0().contains(str)) || ((jlbVar = profileActivity.I2) != null && ((jlbVar.has_link || lc2.t0(jlbVar)) && ("uk".equals(str) || "ru".equals(str)))));
        cvVar.run();
    }

    @Override // cef
    public final void e(yyb yybVar) {
        ((u6a) this.c).m0(this.b, (n57) this.d, (TL_keyboard.KeyboardButtonProto) this.a, yybVar, (TwoStepVerificationActivity) this.e, (ku1) this.f);
    }

    @Override // qk
    public final void y(int i, int i2, boolean z) {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
        dsb dsbVar = (dsb) this.d;
        String str = (String) this.a;
        j57 j57Var = (j57) this.f;
        float f = ChatActivityEnterView.s9;
        chatActivityEnterView.r(dsbVar, str, this.e, j57Var, this.b, z, i, i2);
    }

    public /* synthetic */ cv1(ChatActivityEnterView chatActivityEnterView, dsb dsbVar, String str, Object obj, j57 j57Var, boolean z) {
        this.c = chatActivityEnterView;
        this.d = dsbVar;
        this.a = str;
        this.e = obj;
        this.f = j57Var;
        this.b = z;
    }

    public /* synthetic */ cv1(ProfileActivity profileActivity, String[] strArr, boolean[] zArr, String str, boolean z, cv cvVar) {
        this.c = profileActivity;
        this.d = strArr;
        this.e = zArr;
        this.a = str;
        this.b = z;
        this.f = cvVar;
    }
}
