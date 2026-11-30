// default package

import android.content.Context;
import android.graphics.Canvas;
import android.os.Bundle;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.View;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class af implements ed, xt2, efc, dk7, cfc, lt6, ijb, NativeInstance.PayloadCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ af(int i, Context context, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.a = (byte) 18;
        this.b = i;
        this.c = context;
        this.d = tL_messages_stickerSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    @Override // xt2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        tca tcaVar;
        cz6 cz6Var = (cz6) this.c;
        by6 by6Var = (by6) this.d;
        try {
            tcaVar = (tca) ((a96) obj).get();
            yye.l(tcaVar, "SessionResult must not be null");
        } catch (InterruptedException e) {
            e = e;
            bid.g("MediaSessionStub", "Session operation failed", e);
            tcaVar = new tca(!(e.getCause() instanceof UnsupportedOperationException) ? -6 : -1);
        } catch (CancellationException e2) {
            bid.g("MediaSessionStub", "Session operation cancelled", e2);
            tcaVar = new tca(1);
        } catch (ExecutionException e3) {
            e = e3;
            bid.g("MediaSessionStub", "Session operation failed", e);
            tcaVar = new tca(!(e.getCause() instanceof UnsupportedOperationException) ? -6 : -1);
        }
        w07.W(cz6Var, by6Var, this.b, tcaVar);
    }

    @Override // dk7
    public final void b(Canvas canvas) {
        on9 on9Var = (on9) this.c;
        View view = (View) this.d;
        AtomicReference atomicReference = on9Var.E;
        StaticLayout staticLayout = on9Var.b;
        ArrayList arrayList = on9Var.x;
        zra.h(view, false, this.b, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        jsa.a(canvas, on9Var.b);
        gm.drawAnimatedEmojis(canvas, on9Var.b, on9Var.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override // lt6
    public final void c(String str, ArrayList arrayList) {
        o7b o7bVar = (o7b) this.c;
        HashMap hashMap = (HashMap) this.d;
        p7b p7bVar = o7bVar.a;
        int i = p7bVar.Q;
        HashMap hashMap2 = p7bVar.J;
        if (this.b == i) {
            int size = arrayList.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                String str2 = ((kt6) arrayList.get(i2)).a;
                ArrayList arrayList2 = (ArrayList) hashMap.get(str2);
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    o7bVar.a();
                    if (!hashMap2.containsKey(arrayList2)) {
                        hashMap2.put(arrayList2, str2);
                        p7bVar.K.add(arrayList2);
                        z = true;
                    }
                }
            }
            if (z) {
                p7bVar.f();
            }
        }
    }

    @Override // cfc
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        Context context = (Context) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        int i = this.b;
        String V = y57.V(document, "😀", Integer.valueOf(i));
        String str = TextUtils.isEmpty(V) ? "😀" : V;
        hd hdVar = new hd(3, null, context);
        TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet = new TLRPC.TL_stickers_addStickerToSet();
        tL_stickers_addStickerToSet.stickerset = ot6.b0(tL_messages_stickerSet.set);
        tL_stickers_addStickerToSet.sticker = ot6.c0(document, str);
        ConnectionsManager.getInstance(pdc.t0).sendRequest(tL_stickers_addStickerToSet, new eu0((Object) hdVar, i, (Object) document, obj, (Object) tL_stickers_addStickerToSet, (byte) 13));
        try {
            hdVar.q(350L);
        } catch (Exception unused) {
        }
    }

    @Override // efc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        zn7 zn7Var = (zn7) this.c;
        wn7 wn7Var = (wn7) this.d;
        tac tacVar = (tac) obj;
        View view = (View) obj2;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        if (view instanceof w94) {
            throw null;
        }
        Object obj3 = tacVar.H;
        boolean z = obj3 instanceof y57;
        int i = this.b;
        int i2 = -1;
        if (!z) {
            int i3 = tacVar.d;
            if (i3 == -1) {
                zn7Var.B0(i, wn7Var.q);
                return;
            } else {
                if (i3 == -2) {
                    zn7Var.A0();
                    return;
                }
                return;
            }
        }
        y57 y57Var = (y57) obj3;
        la4 la4Var = view instanceof la4 ? (la4) view : null;
        if (la4Var != null) {
            float floatValue = f.floatValue();
            float floatValue2 = f2.floatValue();
            ea4 ea4Var = la4Var.y;
            if (la4Var.S >= 1.0f && ea4Var.getVisibility() == 0 && floatValue2 >= ea4Var.getTop() && floatValue2 <= ea4Var.getBottom()) {
                float scrollX = (floatValue + ea4Var.getScrollX()) - la4.h();
                int i4 = 0;
                while (true) {
                    int[] iArr = la4Var.e0;
                    if (i4 >= iArr.length) {
                        break;
                    }
                    if (scrollX >= iArr[i4] && scrollX <= r9 + la4Var.f0[i4]) {
                        i2 = i4;
                        break;
                    }
                    i4++;
                }
            }
        }
        int i5 = i2;
        if (i5 >= 0) {
            ArrayList arrayList = new ArrayList(la4Var.getMedia());
            if (i5 >= arrayList.size() || zn7Var.getParentActivity() == null) {
                return;
            }
            String f3 = ab4.f((y57) arrayList.get(i5));
            y57 message = la4Var.getMessage();
            db4 m0 = f3 != null ? zn7Var.m0(i, message, "open_media", f3) : null;
            y57 y57Var2 = (y57) arrayList.get(0);
            PhotoViewer.q0().T1(null, zn7Var, null);
            if (!PhotoViewer.q0().n1(arrayList, i5, y57.B0(y57Var2.k), 0L, 0L, new on7(zn7Var, i, message)) || m0 == null) {
                return;
            }
            zn7Var.g0(m0, true, null);
            return;
        }
        if (la4Var != null && la4Var.S > 0.5f && la4Var.M && la4Var.b0 > la4Var.c0 && la4Var.T < 1.0f) {
            String E0 = zn7.E0(i, y57Var);
            HashMap hashMap = zn7Var.W;
            xn7 xn7Var = (xn7) hashMap.get(E0);
            if (xn7Var == null || xn7Var.b < 1.0f) {
                zn7Var.I0(zn7Var.m0(i, y57Var, "expand", null));
            }
            if (xn7Var == null) {
                xn7Var = new xn7(zn7Var, 0.0f, 0.0f);
                hashMap.put(E0, xn7Var);
            }
            xn7Var.a(1.0f);
            return;
        }
        Bundle bundle = new Bundle();
        long B0 = y57.B0(y57Var.k);
        bundle.putLong(B0 < 0 ? "chat_id" : "user_id", Math.abs(B0));
        bundle.putInt("message_id", y57Var.e1());
        bundle.putBoolean("from_news", true);
        bundle.putBoolean("for_news", true);
        if (zn7Var.getMessagesController().C(bundle, zn7Var, null, null)) {
            cv1 cv1Var = new cv1(bundle);
            cv1Var.ub = y57Var;
            zn7Var.a0.b();
            zn7Var.G0(cv1Var, i, y57Var);
            zn7Var.presentFragment(cv1Var);
        }
    }

    @Override // ijb
    public final Object j() {
        ba0 ba0Var = (ba0) this.c;
        ((zm3) ba0Var.d).E((ta0) this.d, this.b + 1, false);
        return null;
    }

    @Override // org.telegram.messenger.voip.NativeInstance.PayloadCallback
    public final void run(int i, String str) {
        ((VoIPService) this.c).lambda$createGroupInstance$70(this.b, (boolean[]) this.d, i, str);
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                hj hjVar = (hj) obj2;
                pg7 pg7Var = (pg7) obj;
                String trim = hjVar.getText().toString().trim();
                if (trim.length() <= i2 && !trim.isEmpty()) {
                    pg7Var.a(trim);
                    hdVar.dismiss();
                    break;
                } else {
                    gl.A3(hjVar);
                    break;
                }
                break;
            case 1:
                l41 l41Var = (l41) obj2;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj;
                String obj3 = l41Var.getText().toString();
                if (obj3.length() <= 32) {
                    s41 d = s41.d(i2);
                    TL_account.TL_businessChatLink c = d.c(tL_businessChatLink.link);
                    if (c != null) {
                        TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                        tL_inputBusinessChatLink.message = c.message;
                        tL_inputBusinessChatLink.entities = c.entities;
                        tL_inputBusinessChatLink.title = obj3;
                        d.b(c, tL_inputBusinessChatLink, null);
                    }
                    hdVar.dismiss();
                    break;
                } else {
                    gl.A3(l41Var);
                    break;
                }
            case 2:
                cv1 cv1Var = (cv1) obj2;
                cv1Var.getMessagesController().L3(cv1Var.e, cv1Var.f, this.b, false, !r4[1], ((boolean[]) obj)[0]);
                w21 B = e31.B(cv1Var, true, null, null, cv1Var.Ca);
                B.j();
                a21 a21Var = B.e;
                a21Var.postDelayed(new k11(a21Var, (byte) 2), 550L);
                break;
            case 3:
                ((cv1) obj2).C9(i2, (y57) obj);
                break;
            case 4:
            case 5:
            case 9:
            case 10:
            case 13:
            case 14:
            default:
                ((StickersActivity) obj2).i0(i2, (ArrayList) obj);
                break;
            case 6:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                ha5 ha5Var = ((e95) obj2).r1.b;
                ha5Var.T2.C(i2, editTextBoldCursor.getText().toString());
                gl.u1(editTextBoldCursor);
                ha5Var.d1().j(i2 == 0 ? 39 : 100, 0L, null);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().playStartRecordSound();
                    break;
                }
                break;
            case 7:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                HashMap hashMap = (HashMap) obj;
                String str = LaunchActivity.C1;
                ArrayList arrayList = launchActivity.e0;
                if (!arrayList.isEmpty() && gl.I1((e) b00.g(1, arrayList))) {
                    yd6 yd6Var = new yd6(0);
                    yd6Var.M0 = new vg((Object) hashMap, i2, (byte) 9);
                    launchActivity.t0(yd6Var);
                    break;
                }
                break;
            case 8:
                ((yd6) obj2).H0(900, i2, (TLRPC.User) obj);
                break;
            case 11:
                otc.K0(i2, (kqb) obj, (Context) obj2);
                break;
            case 12:
                ((PasscodeActivity) obj2).p0((cs7) obj, i2);
                break;
            case 15:
                ty9 ty9Var = (ty9) obj2;
                TLRPC.Reaction reaction = (TLRPC.Reaction) obj;
                String obj4 = ty9Var.getText().toString();
                if (obj4.length() <= 12) {
                    ce7.s1(i2).w4(e79.d(reaction), obj4);
                    hdVar.dismiss();
                    break;
                } else {
                    gl.A3(ty9Var);
                    break;
                }
            case 16:
                ((SessionsActivity) obj2).i0(i2, (boolean[]) obj);
                break;
        }
    }

    public /* synthetic */ af(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ af(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
