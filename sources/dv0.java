// default package

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dv0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ dv0(b61 b61Var, ly0[] ly0VarArr, int i, TLObject tLObject, String str) {
        this.a = (byte) 12;
        this.c = b61Var;
        this.e = ly0VarArr;
        this.b = i;
        this.f = tLObject;
        this.d = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.e;
        Object obj3 = this.f;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                pl.e3(new eu((pw0) obj4, (String) obj, tLObject, tL_error, this.b, (lw0) obj2, (nw0) obj3));
                break;
            case 1:
                pl.e3(new bf(tLObject, this.b, (qd) obj4, (Context) obj, (hvb) obj2, (jg5) obj3));
                break;
            case 2:
                pl.e3(new bf(obj4, this.b, tLObject, obj, obj2, obj3, (byte) 5));
                break;
            case 3:
                pl.e3(new eu(tL_error, tLObject, (ArrayList) obj4, this.b, (AtomicInteger) obj, (ArrayList) obj2, (no1) obj3));
                break;
            case 4:
                pl.e3(new eu((qd) obj4, (k11) obj, tLObject, this.b, (Activity) obj2, (TLRPC.TL_inputGroupCallSlug) obj3, tL_error));
                break;
            case 5:
                String str = LaunchActivity.C1;
                pl.e3(new eu((nt7) obj4, tLObject, obj2, (TLObject) tL_error, obj3, this.b, (String) obj, (byte) 9));
                break;
            case 6:
                String str2 = LaunchActivity.C1;
                pl.e3(new eu((LaunchActivity) obj4, tL_error, tLObject, (TLRPC.TL_inputInvoiceSlug) obj2, (oh5) obj3, this.b, (String) obj));
                break;
            case 7:
                String str3 = LaunchActivity.C1;
                pl.e3(new eu((LaunchActivity) obj4, tL_error, tLObject, this.b, (qd) obj2, (oh5) obj3, (String) obj));
                break;
            case 8:
                pl.e3(new eu((w57) obj4, this.b, (ArrayList) obj, (lm6) obj2, tL_error, tLObject, (kh7) obj3));
                break;
            case 9:
                pl.e3(new bf((Object) tLObject, this.b, (TLObject) obj4, obj, obj2, obj3, (byte) 8));
                break;
            case 10:
                pl.e3(new bf((KeyEvent.Callback) obj4, obj, this.b, (Object) tLObject, obj2, (TLObject) obj3, (byte) 9));
                break;
            case 11:
                pl.e3(new bf((b61) obj4, tLObject, (ly0[]) obj, (hvb) obj2, this.b, (TLRPC.TL_messages_checkChatInvite) obj3));
                break;
            case 12:
                pl.e3(new zb7(obj4, obj2, this.b, obj3, obj, (byte) 28));
                break;
            case 13:
                pl.e3(new eu((qd) obj4, tLObject, this.b, (TLRPC.Document) obj, tL_error, this.e, (TLRPC.TL_stickers_addStickerToSet) obj3));
                break;
            default:
                pl.e3(new bf((dfb) obj4, tLObject, this.d, (ArrayList) obj2, (boolean[]) obj3, this.b));
                break;
        }
    }

    public /* synthetic */ dv0(int i, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ dv0(b61 b61Var, ly0[] ly0VarArr, hvb hvbVar, int i, TLRPC.TL_messages_checkChatInvite tL_messages_checkChatInvite) {
        this.a = (byte) 11;
        this.c = b61Var;
        this.d = ly0VarArr;
        this.e = hvbVar;
        this.b = i;
        this.f = tL_messages_checkChatInvite;
    }

    public /* synthetic */ dv0(dfb dfbVar, Object obj, ArrayList arrayList, boolean[] zArr, int i) {
        this.a = (byte) 14;
        this.c = dfbVar;
        this.d = obj;
        this.e = arrayList;
        this.f = zArr;
        this.b = i;
    }

    public /* synthetic */ dv0(KeyEvent.Callback callback, Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = callback;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.f = obj3;
    }

    public /* synthetic */ dv0(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ dv0(LaunchActivity launchActivity, int i, qd qdVar, oh5 oh5Var, String str) {
        this.a = (byte) 7;
        this.c = launchActivity;
        this.b = i;
        this.e = qdVar;
        this.f = oh5Var;
        this.d = str;
    }

    public /* synthetic */ dv0(LaunchActivity launchActivity, Object obj, Object obj2, int i, String str, byte b) {
        this.a = b;
        this.c = launchActivity;
        this.e = obj;
        this.f = obj2;
        this.b = i;
        this.d = str;
    }
}
