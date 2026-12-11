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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class nv0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ nv0(l61 l61Var, vy0[] vy0VarArr, int i, TLObject tLObject, String str) {
        this.a = (byte) 12;
        this.c = l61Var;
        this.e = vy0VarArr;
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
                am.f3(new ou((zw0) obj4, (String) obj, tLObject, tL_error, this.b, (uw0) obj2, (ww0) obj3));
                break;
            case 1:
                am.f3(new nf(tLObject, this.b, (ce) obj4, (Context) obj, (ewb) obj2, (th5) obj3));
                break;
            case 2:
                am.f3(new nf(obj4, this.b, tLObject, obj, obj2, obj3, (byte) 5));
                break;
            case 3:
                am.f3(new ou(tL_error, tLObject, (ArrayList) obj4, this.b, (AtomicInteger) obj, (ArrayList) obj2, (wo1) obj3));
                break;
            case 4:
                am.f3(new ou((ce) obj4, (u11) obj, tLObject, this.b, (Activity) obj2, (TLRPC.TL_inputGroupCallSlug) obj3, tL_error));
                break;
            case 5:
                String str = LaunchActivity.D1;
                am.f3(new ou((nu7) obj4, tLObject, obj2, (TLObject) tL_error, obj3, this.b, (String) obj, (byte) 9));
                break;
            case 6:
                String str2 = LaunchActivity.D1;
                am.f3(new ou((LaunchActivity) obj4, tL_error, tLObject, (TLRPC.TL_inputInvoiceSlug) obj2, (b76) obj3, this.b, (String) obj));
                break;
            case 7:
                String str3 = LaunchActivity.D1;
                am.f3(new ou((LaunchActivity) obj4, tL_error, tLObject, this.b, (ce) obj2, (b76) obj3, (String) obj));
                break;
            case 8:
                am.f3(new ou((u67) obj4, this.b, (ArrayList) obj, (vn6) obj2, tL_error, tLObject, (li7) obj3));
                break;
            case 9:
                am.f3(new nf((Object) tLObject, this.b, (TLObject) obj4, obj, obj2, obj3, (byte) 8));
                break;
            case 10:
                am.f3(new nf((KeyEvent.Callback) obj4, obj, this.b, (Object) tLObject, obj2, (TLObject) obj3, (byte) 9));
                break;
            case 11:
                am.f3(new nf((l61) obj4, tLObject, (vy0[]) obj, (ewb) obj2, this.b, (TLRPC.TL_messages_checkChatInvite) obj3));
                break;
            case 12:
                am.f3(new ad7(obj4, obj2, this.b, obj3, obj, (byte) 28));
                break;
            case 13:
                am.f3(new ou((ce) obj4, tLObject, this.b, (TLRPC.Document) obj, tL_error, this.e, (TLRPC.TL_stickers_addStickerToSet) obj3));
                break;
            default:
                am.f3(new nf((cgb) obj4, tLObject, this.d, (ArrayList) obj2, (boolean[]) obj3, this.b));
                break;
        }
    }

    public /* synthetic */ nv0(int i, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ nv0(l61 l61Var, vy0[] vy0VarArr, ewb ewbVar, int i, TLRPC.TL_messages_checkChatInvite tL_messages_checkChatInvite) {
        this.a = (byte) 11;
        this.c = l61Var;
        this.d = vy0VarArr;
        this.e = ewbVar;
        this.b = i;
        this.f = tL_messages_checkChatInvite;
    }

    public /* synthetic */ nv0(cgb cgbVar, Object obj, ArrayList arrayList, boolean[] zArr, int i) {
        this.a = (byte) 14;
        this.c = cgbVar;
        this.d = obj;
        this.e = arrayList;
        this.f = zArr;
        this.b = i;
    }

    public /* synthetic */ nv0(KeyEvent.Callback callback, Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = callback;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.f = obj3;
    }

    public /* synthetic */ nv0(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ nv0(LaunchActivity launchActivity, int i, ce ceVar, b76 b76Var, String str) {
        this.a = (byte) 7;
        this.c = launchActivity;
        this.b = i;
        this.e = ceVar;
        this.f = b76Var;
        this.d = str;
    }

    public /* synthetic */ nv0(LaunchActivity launchActivity, Object obj, Object obj2, int i, String str, byte b) {
        this.a = b;
        this.c = launchActivity;
        this.e = obj;
        this.f = obj2;
        this.b = i;
        this.d = str;
    }
}
