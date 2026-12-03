// default package

import android.os.Build;
import android.os.Bundle;
import android.view.Choreographer;
import android.widget.ImageView;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.webrtc.EglBase;
import org.webrtc.EglBase10Impl;
import org.webrtc.EglBase14Impl;
import org.webrtc.EglRenderer;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cf3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cf3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        fua fuaVar;
        e94 e94Var;
        int i;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                mf3 mf3Var = (mf3) obj;
                if (mf3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (fuaVar = mf3Var.i) != null && fuaVar.b && (e94Var = mf3Var.a) != null) {
                    e94Var.h.c(10, null).b();
                    break;
                }
                break;
            case 1:
                ((qf3) obj).i.y();
                break;
            case 2:
                ly0[] ly0VarArr = (ly0[]) obj;
                ly0 ly0Var = ly0VarArr[0];
                if (ly0Var != null) {
                    ly0Var.dismiss();
                    ly0VarArr[0] = null;
                    break;
                }
                break;
            case 3:
                ns3 q = ns3.q(((k5) obj).a);
                q.getMessagesStorage().a.b(new js3(q, b2));
                break;
            case 4:
                ((rm3) obj).updateColors();
                break;
            case 5:
                ((xec) obj).updateColors();
                break;
            case 6:
                ((l9) obj).updateColors();
                break;
            case 7:
                ((sl3) ((fp2) obj).b).g0.setAlpha(1.0f);
                break;
            case 8:
                Bundle bundle = new Bundle();
                sl3 sl3Var = ((dl3) obj).a;
                i = ((e) sl3Var).currentAccount;
                bundle.putLong("user_id", ygc.h(i).e());
                bundle.putBoolean("my_profile", true);
                sl3Var.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 9:
                sl3 sl3Var2 = ((gl3) obj).I0;
                sl3Var2.showDialog(new dq8((e) sl3Var2, 9, true));
                sl3Var2.A0.setIsEditing(false);
                sl3Var2.d5(false);
                break;
            case 10:
                sl3 sl3Var3 = ((jl3) obj).b;
                sl3Var3.A0.setIsEditing(true);
                sl3Var3.d5(true);
                break;
            case 11:
                tl3 tl3Var = (tl3) obj;
                tl3Var.a.a(!r0.f, true);
                pl.f3(tl3Var.f, 3000L);
                break;
            case 12:
                ((u2a) obj).W(false);
                break;
            case 13:
                s2a s2aVar = (s2a) obj;
                kj4 kj4Var = s2aVar.B0;
                if (kj4Var != null) {
                    ((xi3) kj4Var).i(false, null, s2aVar.z0, s2aVar.A0);
                    break;
                }
                break;
            case 14:
                rn3 rn3Var = (rn3) obj;
                rn3Var.c = on3.d;
                rn3Var.J.clear();
                int i2 = rn3Var.G0;
                if (i2 >= 0 && i2 < rn3Var.b()) {
                    rn3Var.g(rn3Var.G0);
                }
                rn3Var.P();
                break;
            case 15:
                xn3 xn3Var = ((vn3) obj).d;
                xn3Var.s = false;
                xn3Var.w = null;
                Choreographer.getInstance().removeFrameCallback(xn3Var);
                xn3Var.G = 0L;
                dyc dycVar = (dyc) xn3Var;
                fyc fycVar = dycVar.M;
                if (fycVar.d == dycVar) {
                    fycVar.h();
                    break;
                }
                break;
            case 16:
                ((zn3) obj).c(null, null);
                break;
            case 17:
                pl.G3((wy1) obj);
                break;
            case 18:
                ((xs3) obj).a(false);
                break;
            case 19:
                ((kv3) obj).a();
                break;
            case 20:
                pl.v1(((gaa) obj).b.getEditText());
                break;
            case 21:
                ((ow3) obj).e();
                break;
            case 22:
                ((ww3) obj).removeSelfFromStack();
                break;
            case 23:
                ((EglBase10Impl.EglConnection) obj).lambda$new$0();
                break;
            case 24:
                ((EglBase14Impl.EglConnection) obj).lambda$new$0();
                break;
            case 25:
                ((EglRenderer) obj).renderFrameOnRenderThread();
                break;
            case 26:
                ((EglBase.EglConnection) obj).release();
                break;
            case 27:
                l11.u(((mx3) ((fv) obj).b).getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 28:
                mx3 mx3Var = ((lx3) obj).a;
                mx3Var.n1.setVisibility(4);
                mx3Var.m1.setVisibility(4);
                ImageView imageView = mx3Var.s1;
                imageView.setEnabled(true);
                imageView.setAlpha(1.0f);
                break;
            default:
                xx3 xx3Var = (xx3) obj;
                ArrayList arrayList = xx3Var.y;
                ArrayList arrayList2 = xx3Var.x;
                if (xx3Var.r != 0) {
                    TLRPC.TL_sendMessageEmojiInteraction tL_sendMessageEmojiInteraction = new TLRPC.TL_sendMessageEmojiInteraction();
                    tL_sendMessageEmojiInteraction.msg_id = xx3Var.r;
                    tL_sendMessageEmojiInteraction.emoticon = xx3Var.w;
                    tL_sendMessageEmojiInteraction.interaction = new TLRPC.TL_dataJSON();
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("v", 1);
                        JSONArray jSONArray = new JSONArray();
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("i", ((Integer) arrayList.get(i3)).intValue() + 1);
                            jSONObject2.put("t", ((Long) arrayList2.get(i3)).longValue() / 1000.0f);
                            jSONArray.put(i3, jSONObject2);
                        }
                        jSONObject.put("a", jSONArray);
                        tL_sendMessageEmojiInteraction.interaction.data = jSONObject.toString();
                        TLRPC.TL_messages_setTyping tL_messages_setTyping = new TLRPC.TL_messages_setTyping();
                        long j = xx3Var.K;
                        if (j != 0) {
                            tL_messages_setTyping.top_msg_id = (int) j;
                            tL_messages_setTyping.flags |= 1;
                        }
                        tL_messages_setTyping.action = tL_sendMessageEmojiInteraction;
                        tL_messages_setTyping.peer = ah7.s1(xx3Var.b).j1(xx3Var.J);
                        ConnectionsManager.getInstance(xx3Var.b).sendRequest(tL_messages_setTyping, null);
                        xx3Var.r = 0;
                        xx3Var.w = null;
                        xx3Var.s = 0L;
                        arrayList2.clear();
                        arrayList.clear();
                    } catch (JSONException e) {
                        xx3Var.r = 0;
                        xx3Var.w = null;
                        xx3Var.s = 0L;
                        arrayList2.clear();
                        arrayList.clear();
                        ve4.g(e, true);
                    }
                }
                xx3Var.E = null;
                break;
        }
    }
}
