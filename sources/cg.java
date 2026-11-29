// default package

import android.content.Context;
import android.graphics.Canvas;
import android.os.Bundle;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.View;
import android.widget.HorizontalScrollView;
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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cg implements fe, tu2, pfc, yk7, nfc, fu6, sjb, NativeInstance.PayloadCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ cg(int i, Context context, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.a = (byte) 18;
        this.b = i;
        this.c = context;
        this.d = tL_messages_stickerSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    @Override // tu2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        zca zcaVar;
        vz6 vz6Var = (vz6) this.c;
        uy6 uy6Var = (uy6) this.d;
        try {
            zcaVar = (zca) ((v96) obj).get();
            kze.l(zcaVar, "SessionResult must not be null");
        } catch (InterruptedException e) {
            e = e;
            rid.g("MediaSessionStub", "Session operation failed", e);
            zcaVar = new zca(!(e.getCause() instanceof UnsupportedOperationException) ? -6 : -1);
        } catch (CancellationException e2) {
            rid.g("MediaSessionStub", "Session operation cancelled", e2);
            zcaVar = new zca(1);
        } catch (ExecutionException e3) {
            e = e3;
            rid.g("MediaSessionStub", "Session operation failed", e);
            zcaVar = new zca(!(e.getCause() instanceof UnsupportedOperationException) ? -6 : -1);
        }
        p17.W(vz6Var, uy6Var, this.b, zcaVar);
    }

    @Override // yk7
    public final void b(Canvas canvas) {
        yn9 yn9Var = (yn9) this.c;
        View view = (View) this.d;
        AtomicReference atomicReference = yn9Var.E;
        StaticLayout staticLayout = yn9Var.b;
        ArrayList arrayList = yn9Var.x;
        isa.g(view, false, this.b, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        ssa.a(canvas, yn9Var.b);
        hn.drawAnimatedEmojis(canvas, yn9Var.b, yn9Var.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override // fu6
    public final void c(String str, ArrayList arrayList) {
        v7b v7bVar = (v7b) this.c;
        HashMap hashMap = (HashMap) this.d;
        w7b w7bVar = v7bVar.a;
        int i = w7bVar.Q;
        HashMap hashMap2 = w7bVar.J;
        if (this.b == i) {
            int size = arrayList.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                String str2 = ((eu6) arrayList.get(i2)).a;
                ArrayList arrayList2 = (ArrayList) hashMap.get(str2);
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    v7bVar.a();
                    if (!hashMap2.containsKey(arrayList2)) {
                        hashMap2.put(arrayList2, str2);
                        w7bVar.K.add(arrayList2);
                        z = true;
                    }
                }
            }
            if (z) {
                w7bVar.f();
            }
        }
    }

    @Override // nfc
    public final void h(Object obj, TLRPC.Document document, Boolean bool) {
        Context context = (Context) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        int i = this.b;
        String V = s67.V(document, "😀", Integer.valueOf(i));
        String str = TextUtils.isEmpty(V) ? "😀" : V;
        ie ieVar = new ie(3, null, context);
        TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet = new TLRPC.TL_stickers_addStickerToSet();
        tL_stickers_addStickerToSet.stickerset = iu6.b0(tL_messages_stickerSet.set);
        tL_stickers_addStickerToSet.sticker = iu6.c0(document, str);
        ConnectionsManager.getInstance(aec.t0).sendRequest(tL_stickers_addStickerToSet, new ev0((Object) ieVar, i, (Object) document, obj, (Object) tL_stickers_addStickerToSet, (byte) 13));
        try {
            ieVar.q(350L);
        } catch (Exception unused) {
        }
    }

    @Override // sjb
    public final Object k() {
        bb0 bb0Var = (bb0) this.c;
        ((wn3) bb0Var.d).E((tb0) this.d, this.b + 1, false);
        return null;
    }

    @Override // pfc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        qo7 qo7Var = (qo7) this.c;
        oo7 oo7Var = (oo7) this.d;
        ebc ebcVar = (ebc) obj;
        View view = (View) obj2;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        Object obj3 = ebcVar.H;
        boolean z = obj3 instanceof s67;
        int i = this.b;
        int i2 = -1;
        if (!z) {
            int i3 = ebcVar.d;
            if (i3 == -1) {
                qo7Var.w0(i, oo7Var.q);
                return;
            } else {
                if (i3 == -2) {
                    qo7Var.v0();
                    return;
                }
                return;
            }
        }
        s67 s67Var = (s67) obj3;
        ya4 ya4Var = view instanceof ya4 ? (ya4) view : null;
        if (ya4Var != null) {
            float floatValue = f.floatValue();
            float floatValue2 = f2.floatValue();
            HorizontalScrollView horizontalScrollView = ya4Var.y;
            if (ya4Var.R >= 1.0f && horizontalScrollView.getVisibility() == 0 && floatValue2 >= horizontalScrollView.getTop() && floatValue2 <= horizontalScrollView.getBottom()) {
                float scrollX = (floatValue + horizontalScrollView.getScrollX()) - ya4.g();
                int i4 = 0;
                while (true) {
                    int[] iArr = ya4Var.d0;
                    if (i4 >= iArr.length) {
                        break;
                    }
                    if (scrollX >= iArr[i4] && scrollX <= r10 + ya4Var.e0[i4]) {
                        i2 = i4;
                        break;
                    }
                    i4++;
                }
            }
        }
        int i5 = i2;
        if (i5 >= 0) {
            ArrayList arrayList = new ArrayList(ya4Var.getMedia());
            if (i5 >= arrayList.size() || qo7Var.getParentActivity() == null) {
                return;
            }
            String f3 = hb4.f((s67) arrayList.get(i5));
            s67 message = ya4Var.getMessage();
            kb4 n0 = f3 != null ? qo7Var.n0(i, message, "open_media", f3) : null;
            s67 s67Var2 = (s67) arrayList.get(0);
            PhotoViewer.r0().T1(null, qo7Var, null);
            if (!PhotoViewer.r0().n1(arrayList, i5, s67.B0(s67Var2.k), 0L, 0L, new fo7(i, message, qo7Var)) || n0 == null) {
                return;
            }
            qo7Var.h0(n0, true, null);
            return;
        }
        if (ya4Var != null && ya4Var.R > 0.5f && ya4Var.L && ya4Var.a0 > ya4Var.b0 && ya4Var.S < 1.0f) {
            String z0 = qo7.z0(i, s67Var);
            HashMap hashMap = qo7Var.W;
            po7 po7Var = (po7) hashMap.get(z0);
            if (po7Var == null || po7Var.b < 1.0f) {
                qo7Var.D0(qo7Var.n0(i, s67Var, "expand", null));
            }
            if (po7Var == null) {
                po7Var = new po7(qo7Var, 0.0f, 0.0f);
                hashMap.put(z0, po7Var);
            }
            po7Var.a(1.0f);
            return;
        }
        Bundle bundle = new Bundle();
        long B0 = s67.B0(s67Var.k);
        bundle.putLong(B0 < 0 ? "chat_id" : "user_id", Math.abs(B0));
        bundle.putInt("message_id", s67Var.e1());
        bundle.putBoolean("from_news", true);
        bundle.putBoolean("for_news", true);
        if (qo7Var.getMessagesController().C(bundle, qo7Var, null, null)) {
            zv1 zv1Var = new zv1(bundle);
            zv1Var.ub = s67Var;
            qo7Var.a0.b();
            qo7Var.B0(zv1Var, i, s67Var);
            qo7Var.presentFragment(zv1Var);
        }
    }

    @Override // org.telegram.messenger.voip.NativeInstance.PayloadCallback
    public final void run(int i, String str) {
        ((VoIPService) this.c).lambda$createGroupInstance$70(this.b, (boolean[]) this.d, i, str);
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ik ikVar = (ik) obj2;
                lh7 lh7Var = (lh7) obj;
                String trim = ikVar.getText().toString().trim();
                if (trim.length() <= i2 && !trim.isEmpty()) {
                    lh7Var.a(trim);
                    ieVar.dismiss();
                    break;
                } else {
                    hm.z3(ikVar);
                    break;
                }
                break;
            case 1:
                k51 k51Var = (k51) obj2;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj;
                String obj3 = k51Var.getText().toString();
                if (obj3.length() <= 32) {
                    r51 d = r51.d(i2);
                    TL_account.TL_businessChatLink c = d.c(tL_businessChatLink.link);
                    if (c != null) {
                        TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                        tL_inputBusinessChatLink.message = c.message;
                        tL_inputBusinessChatLink.entities = c.entities;
                        tL_inputBusinessChatLink.title = obj3;
                        d.b(c, tL_inputBusinessChatLink, null);
                    }
                    ieVar.dismiss();
                    break;
                } else {
                    hm.z3(k51Var);
                    break;
                }
            case 2:
                zv1 zv1Var = (zv1) obj2;
                zv1Var.getMessagesController().M3(zv1Var.e, zv1Var.f, this.b, false, !r4[1], ((boolean[]) obj)[0]);
                v31 B = d41.B(zv1Var, true, null, null, zv1Var.Ca);
                B.j();
                z21 z21Var = B.e;
                z21Var.postDelayed(new j21(z21Var, (byte) 2), 550L);
                break;
            case 3:
                ((zv1) obj2).D9(i2, (s67) obj);
                break;
            case 4:
            case 5:
            case 9:
            case 10:
            case 13:
            case 14:
            default:
                ((StickersActivity) obj2).k0(i2, (ArrayList) obj);
                break;
            case 6:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                db5 db5Var = ((z95) obj2).r1.b;
                db5Var.T2.C(i2, editTextBoldCursor.getText().toString());
                hm.t1(editTextBoldCursor);
                db5Var.d1().j(i2 == 0 ? 39 : 100, 0L, null);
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
                if (!arrayList.isEmpty() && hm.H1((e) b10.g(1, arrayList))) {
                    te6 te6Var = new te6(0);
                    te6Var.M0 = new wh((Object) hashMap, i2, (byte) 9);
                    launchActivity.t0(te6Var);
                    break;
                }
                break;
            case 8:
                ((te6) obj2).I0(900, i2, (TLRPC.User) obj);
                break;
            case 11:
                ytc.L0(i2, (wqb) obj, (Context) obj2);
                break;
            case 12:
                ((PasscodeActivity) obj2).r0((ns7) obj, i2);
                break;
            case 15:
                cz9 cz9Var = (cz9) obj2;
                TLRPC.Reaction reaction = (TLRPC.Reaction) obj;
                String obj4 = cz9Var.getText().toString();
                if (obj4.length() <= 12) {
                    ye7.t1(i2).x4(l79.d(reaction), obj4);
                    ieVar.dismiss();
                    break;
                } else {
                    hm.z3(cz9Var);
                    break;
                }
            case 16:
                ((SessionsActivity) obj2).k0(i2, (boolean[]) obj);
                break;
        }
    }

    public /* synthetic */ cg(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ cg(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
