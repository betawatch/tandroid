// default package

import android.content.Context;
import android.graphics.Canvas;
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
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class af implements ed, ru2, qhc, fm7, ohc, lv6, ulb, NativeInstance.PayloadCallback {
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
    @Override // ru2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        dfa dfaVar;
        c17 c17Var = (c17) this.c;
        b07 b07Var = (b07) this.d;
        try {
            dfaVar = (dfa) ((bb6) obj).get();
            x1f.l(dfaVar, "SessionResult must not be null");
        } catch (InterruptedException e) {
            e = e;
            ald.g("MediaSessionStub", "Session operation failed", e);
            dfaVar = new dfa(!(e.getCause() instanceof UnsupportedOperationException) ? -6 : -1);
        } catch (CancellationException e2) {
            ald.g("MediaSessionStub", "Session operation cancelled", e2);
            dfaVar = new dfa(1);
        } catch (ExecutionException e3) {
            e = e3;
            ald.g("MediaSessionStub", "Session operation failed", e);
            dfaVar = new dfa(!(e.getCause() instanceof UnsupportedOperationException) ? -6 : -1);
        }
        w27.W(c17Var, b07Var, this.b, dfaVar);
    }

    @Override // fm7
    public final void b(Canvas canvas) {
        yp9 yp9Var = (yp9) this.c;
        View view = (View) this.d;
        AtomicReference atomicReference = yp9Var.E;
        StaticLayout staticLayout = yp9Var.b;
        ArrayList arrayList = yp9Var.x;
        lua.h(view, false, this.b, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        vua.a(canvas, yp9Var.b);
        gm.drawAnimatedEmojis(canvas, yp9Var.b, yp9Var.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override // lv6
    public final void f(String str, ArrayList arrayList) {
        z9b z9bVar = (z9b) this.c;
        HashMap hashMap = (HashMap) this.d;
        aab aabVar = z9bVar.a;
        int i = aabVar.Q;
        HashMap hashMap2 = aabVar.J;
        if (this.b == i) {
            int size = arrayList.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                String str2 = ((kv6) arrayList.get(i2)).a;
                ArrayList arrayList2 = (ArrayList) hashMap.get(str2);
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    z9bVar.a();
                    if (!hashMap2.containsKey(arrayList2)) {
                        hashMap2.put(arrayList2, str2);
                        aabVar.K.add(arrayList2);
                        z = true;
                    }
                }
            }
            if (z) {
                aabVar.f();
            }
        }
    }

    @Override // ohc
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        Context context = (Context) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        int i = this.b;
        String V = a87.V(document, "😀", Integer.valueOf(i));
        String str = TextUtils.isEmpty(V) ? "😀" : V;
        hd hdVar = new hd(3, null, context);
        TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet = new TLRPC.TL_stickers_addStickerToSet();
        tL_stickers_addStickerToSet.stickerset = ov6.b0(tL_messages_stickerSet.set);
        tL_stickers_addStickerToSet.sticker = ov6.c0(document, str);
        ConnectionsManager.getInstance(bgc.t0).sendRequest(tL_stickers_addStickerToSet, new qu0((Object) hdVar, i, (Object) document, obj, (Object) tL_stickers_addStickerToSet, (byte) 13));
        try {
            hdVar.q(350L);
        } catch (Exception unused) {
        }
    }

    @Override // qhc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ((gq7) this.c).E0(this.b, (dq7) this.d, (fdc) obj, (View) obj2, (Float) serializable, (Float) serializable2);
    }

    @Override // ulb
    public final Object n() {
        la0 la0Var = (la0) this.c;
        ((vn3) la0Var.d).F((db0) this.d, this.b + 1, false);
        return null;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                hj hjVar = (hj) obj2;
                ti7 ti7Var = (ti7) obj;
                String trim = hjVar.getText().toString().trim();
                if (trim.length() <= i2 && !trim.isEmpty()) {
                    ti7Var.a(trim);
                    hdVar.dismiss();
                    break;
                } else {
                    gl.A3(hjVar);
                    break;
                }
                break;
            case 1:
                w41 w41Var = (w41) obj2;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj;
                String obj3 = w41Var.getText().toString();
                if (obj3.length() <= 32) {
                    d51 d = d51.d(i2);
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
                    gl.A3(w41Var);
                    break;
                }
            case 2:
                ov1 ov1Var = (ov1) obj2;
                ov1Var.getMessagesController().L3(ov1Var.e, ov1Var.f, this.b, false, !r4[1], ((boolean[]) obj)[0]);
                h31 B = p31.B(ov1Var, true, null, null, ov1Var.Da);
                B.j();
                l21 l21Var = B.e;
                l21Var.postDelayed(new v11(l21Var, (byte) 2), 550L);
                break;
            case 3:
                ((ov1) obj2).B9(i2, (a87) obj);
                break;
            case 4:
            case 5:
            case 9:
            case 10:
            case 13:
            case 14:
            default:
                ((StickersActivity) obj2).j0(i2, (ArrayList) obj);
                break;
            case 6:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                jc5 jc5Var = ((gb5) obj2).n1.b;
                jc5Var.P2.C(i2, editTextBoldCursor.getText().toString());
                gl.u1(editTextBoldCursor);
                jc5Var.X0().j(i2 == 0 ? 39 : 100, 0L, null);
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
                if (!arrayList.isEmpty() && gl.I1((e) m00.g(1, arrayList))) {
                    bg6 bg6Var = new bg6(0);
                    bg6Var.M0 = new vg((Object) hashMap, i2, (byte) 9);
                    launchActivity.t0(bg6Var);
                    break;
                }
                break;
            case 8:
                ((bg6) obj2).H0(900, i2, (TLRPC.User) obj);
                break;
            case 11:
                cwc.N0(i2, (ysb) obj, (Context) obj2);
                break;
            case 12:
                ((PasscodeActivity) obj2).q0((ou7) obj, i2);
                break;
            case 15:
                d1a d1aVar = (d1a) obj2;
                TLRPC.Reaction reaction = (TLRPC.Reaction) obj;
                String obj4 = d1aVar.getText().toString();
                if (obj4.length() <= 12) {
                    fg7.s1(i2).w4(m99.d(reaction), obj4);
                    hdVar.dismiss();
                    break;
                } else {
                    gl.A3(d1aVar);
                    break;
                }
            case 16:
                ((SessionsActivity) obj2).j0(i2, (boolean[]) obj);
                break;
        }
    }

    @Override // org.telegram.messenger.voip.NativeInstance.PayloadCallback
    public final void run(int i, String str) {
        ((VoIPService) this.c).lambda$createGroupInstance$70(this.b, (boolean[]) this.d, i, str);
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
