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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bf implements fd, xt2, lgc, fl7, jgc, nu6, pkb, NativeInstance.PayloadCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ bf(int i, Context context, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.a = (byte) 18;
        this.b = i;
        this.c = context;
        this.d = tL_messages_stickerSet;
    }

    @Override // fl7
    public final void a(Canvas canvas) {
        vo9 vo9Var = (vo9) this.c;
        View view = (View) this.d;
        AtomicReference atomicReference = vo9Var.E;
        StaticLayout staticLayout = vo9Var.b;
        ArrayList arrayList = vo9Var.x;
        hta.h(view, false, this.b, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        rta.a(canvas, vo9Var.b);
        hm.drawAnimatedEmojis(canvas, vo9Var.b, vo9Var.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    @Override // xt2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        zda zdaVar;
        d07 d07Var = (d07) this.c;
        cz6 cz6Var = (cz6) this.d;
        try {
            zdaVar = (zda) ((da6) obj).get();
            u0f.l(zdaVar, "SessionResult must not be null");
        } catch (InterruptedException e) {
            e = e;
            xjd.g("MediaSessionStub", "Session operation failed", e);
            zdaVar = new zda(!(e.getCause() instanceof UnsupportedOperationException) ? -6 : -1);
        } catch (CancellationException e2) {
            xjd.g("MediaSessionStub", "Session operation cancelled", e2);
            zdaVar = new zda(1);
        } catch (ExecutionException e3) {
            e = e3;
            xjd.g("MediaSessionStub", "Session operation failed", e);
            zdaVar = new zda(!(e.getCause() instanceof UnsupportedOperationException) ? -6 : -1);
        }
        x17.W(d07Var, cz6Var, this.b, zdaVar);
    }

    @Override // nu6
    public final void b(String str, ArrayList arrayList) {
        v8b v8bVar = (v8b) this.c;
        HashMap hashMap = (HashMap) this.d;
        w8b w8bVar = v8bVar.a;
        int i = w8bVar.Q;
        HashMap hashMap2 = w8bVar.J;
        if (this.b == i) {
            int size = arrayList.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                String str2 = ((mu6) arrayList.get(i2)).a;
                ArrayList arrayList2 = (ArrayList) hashMap.get(str2);
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    v8bVar.a();
                    if (!hashMap2.containsKey(arrayList2)) {
                        hashMap2.put(arrayList2, str2);
                        w8bVar.K.add(arrayList2);
                        z = true;
                    }
                }
            }
            if (z) {
                w8bVar.f();
            }
        }
    }

    @Override // lgc
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ((ep7) this.c).C0(this.b, (bp7) this.d, (acc) obj, (View) obj2, (Float) serializable, (Float) serializable2);
    }

    @Override // jgc
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        Context context = (Context) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        int i = this.b;
        String V = a77.V(document, "😀", Integer.valueOf(i));
        String str = TextUtils.isEmpty(V) ? "😀" : V;
        id idVar = new id(3, null, context);
        TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet = new TLRPC.TL_stickers_addStickerToSet();
        tL_stickers_addStickerToSet.stickerset = qu6.b0(tL_messages_stickerSet.set);
        tL_stickers_addStickerToSet.sticker = qu6.c0(document, str);
        ConnectionsManager.getInstance(wec.t0).sendRequest(tL_stickers_addStickerToSet, new eu0((Object) idVar, i, (Object) document, obj, (Object) tL_stickers_addStickerToSet, (byte) 13));
        try {
            idVar.q(350L);
        } catch (Exception unused) {
        }
    }

    @Override // pkb
    public final Object n() {
        ba0 ba0Var = (ba0) this.c;
        ((cn3) ba0Var.d).E((ta0) this.d, this.b + 1, false);
        return null;
    }

    @Override // org.telegram.messenger.voip.NativeInstance.PayloadCallback
    public final void run(int i, String str) {
        ((VoIPService) this.c).lambda$createGroupInstance$70(this.b, (boolean[]) this.d, i, str);
    }

    @Override // fd
    public final void u(id idVar, int i) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ij ijVar = (ij) obj2;
                sh7 sh7Var = (sh7) obj;
                String trim = ijVar.getText().toString().trim();
                if (trim.length() <= i2 && !trim.isEmpty()) {
                    sh7Var.a(trim);
                    idVar.dismiss();
                    break;
                } else {
                    hl.A3(ijVar);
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
                    idVar.dismiss();
                    break;
                } else {
                    hl.A3(l41Var);
                    break;
                }
            case 2:
                cv1 cv1Var = (cv1) obj2;
                cv1Var.getMessagesController().L3(cv1Var.e, cv1Var.f, this.b, false, !r4[1], ((boolean[]) obj)[0]);
                w21 B = e31.B(cv1Var, true, null, null, cv1Var.Da);
                B.j();
                a21 a21Var = B.e;
                a21Var.postDelayed(new k11(a21Var, (byte) 2), 550L);
                break;
            case 3:
                ((cv1) obj2).B9(i2, (a77) obj);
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
                lb5 lb5Var = ((ia5) obj2).r1.b;
                lb5Var.T2.C(i2, editTextBoldCursor.getText().toString());
                hl.u1(editTextBoldCursor);
                lb5Var.d1().j(i2 == 0 ? 39 : 100, 0L, null);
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
                if (!arrayList.isEmpty() && hl.I1((e) b00.g(1, arrayList))) {
                    df6 df6Var = new df6(0);
                    df6Var.M0 = new wg((Object) hashMap, i2, (byte) 9);
                    launchActivity.t0(df6Var);
                    break;
                }
                break;
            case 8:
                ((df6) obj2).H0(900, i2, (TLRPC.User) obj);
                break;
            case 11:
                zuc.N0(i2, (trb) obj, (Context) obj2);
                break;
            case 12:
                ((PasscodeActivity) obj2).q0((kt7) obj, i2);
                break;
            case 15:
                a0a a0aVar = (a0a) obj2;
                TLRPC.Reaction reaction = (TLRPC.Reaction) obj;
                String obj4 = a0aVar.getText().toString();
                if (obj4.length() <= 12) {
                    ef7.s1(i2).w4(k89.d(reaction), obj4);
                    idVar.dismiss();
                    break;
                } else {
                    hl.A3(a0aVar);
                    break;
                }
            case 16:
                ((SessionsActivity) obj2).j0(i2, (boolean[]) obj);
                break;
        }
    }

    public /* synthetic */ bf(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ bf(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
