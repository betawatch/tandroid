// default package

import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ly1 implements cl, ec6, arc {
    public final /* synthetic */ Object a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ r28 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ly1(wx1 wx1Var, qh7 qh7Var, epa epaVar, TL_keyboard.KeyboardButtonProto keyboardButtonProto, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
        this.c = epaVar;
        this.b = z;
        this.d = qh7Var;
        this.a = keyboardButtonProto;
        this.e = twoStepVerificationActivity;
        this.f = wx1Var;
    }

    @Override // cl
    public final void B(int i, int i2, boolean z) {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
        TLRPC.Document document = (TLRPC.Document) this.d;
        String str = (String) this.a;
        mh7 mh7Var = (mh7) this.f;
        float f = ChatActivityEnterView.s9;
        chatActivityEnterView.e(document, str, this.e, mh7Var, this.b, z, i, i2);
    }

    @Override // ec6
    public final void a(String str) {
        TLRPC.Chat chat;
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        String[] strArr = (String[]) this.d;
        boolean[] zArr = (boolean[]) this.e;
        String str2 = (String) this.a;
        rv rvVar = (rv) this.f;
        RectF rectF = ProfileActivity.o7;
        strArr[0] = str;
        zArr[0] = str != null && (!str.equals(str2) || str.equals("und")) && ((this.b && !ru9.j0().contains(str)) || ((chat = profileActivity.I2) != null && ((chat.has_link || fh2.t0(chat)) && ("uk".equals(str) || "ru".equals(str)))));
        rvVar.run();
    }

    @Override // arc
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((epa) this.c).m0(this.b, (qh7) this.d, (TL_keyboard.KeyboardButtonProto) this.a, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.e, (wx1) this.f);
    }

    public /* synthetic */ ly1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, Object obj, mh7 mh7Var, boolean z) {
        this.c = chatActivityEnterView;
        this.d = document;
        this.a = str;
        this.e = obj;
        this.f = mh7Var;
        this.b = z;
    }

    public /* synthetic */ ly1(ProfileActivity profileActivity, String[] strArr, boolean[] zArr, String str, boolean z, rv rvVar) {
        this.c = profileActivity;
        this.d = strArr;
        this.e = zArr;
        this.a = str;
        this.b = z;
        this.f = rvVar;
    }
}
