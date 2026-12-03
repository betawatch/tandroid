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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cv0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ cv0(a61 a61Var, ky0[] ky0VarArr, int i, TLObject tLObject, String str) {
        this.a = (byte) 12;
        this.c = a61Var;
        this.e = ky0VarArr;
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
                ol.d3(new du((ow0) obj4, (String) obj, tLObject, tL_error, this.b, (kw0) obj2, (mw0) obj3));
                break;
            case 1:
                ol.d3(new af(tLObject, this.b, (pd) obj4, (Context) obj, (rtb) obj2, (ag5) obj3));
                break;
            case 2:
                ol.d3(new af(obj4, this.b, tLObject, obj, obj2, obj3, (byte) 5));
                break;
            case 3:
                ol.d3(new du(tL_error, tLObject, (ArrayList) obj4, this.b, (AtomicInteger) obj, (ArrayList) obj2, (po1) obj3));
                break;
            case 4:
                ol.d3(new du((pd) obj4, (j11) obj, tLObject, this.b, (Activity) obj2, (TLRPC.TL_inputGroupCallSlug) obj3, tL_error));
                break;
            case 5:
                String str = LaunchActivity.C1;
                ol.d3(new du((zr7) obj4, tLObject, obj2, (TLObject) tL_error, obj3, this.b, (String) obj, (byte) 9));
                break;
            case 6:
                String str2 = LaunchActivity.C1;
                ol.d3(new du((LaunchActivity) obj4, tL_error, tLObject, (TLRPC.TL_inputInvoiceSlug) obj2, (nk5) obj3, this.b, (String) obj));
                break;
            case 7:
                String str3 = LaunchActivity.C1;
                ol.d3(new du((LaunchActivity) obj4, tL_error, tLObject, this.b, (pd) obj2, (nk5) obj3, (String) obj));
                break;
            case 8:
                ol.d3(new du((k57) obj4, this.b, (ArrayList) obj, (zl6) obj2, tL_error, tLObject, (yg7) obj3));
                break;
            case 9:
                ol.d3(new af((Object) tLObject, this.b, (TLObject) obj4, obj, obj2, obj3, (byte) 8));
                break;
            case 10:
                ol.d3(new af((KeyEvent.Callback) obj4, obj, this.b, (Object) tLObject, obj2, (TLObject) obj3, (byte) 9));
                break;
            case 11:
                ol.d3(new af((a61) obj4, tLObject, (ky0[]) obj, (rtb) obj2, this.b, (TLRPC.TL_messages_checkChatInvite) obj3));
                break;
            case 12:
                ol.d3(new nb7(obj4, obj2, this.b, obj3, obj, (byte) 28));
                break;
            case 13:
                ol.d3(new du((pd) obj4, tLObject, this.b, (TLRPC.Document) obj, tL_error, this.e, (TLRPC.TL_stickers_addStickerToSet) obj3));
                break;
            default:
                ol.d3(new af((ndb) obj4, tLObject, this.d, (ArrayList) obj2, (boolean[]) obj3, this.b));
                break;
        }
    }

    public /* synthetic */ cv0(int i, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ cv0(a61 a61Var, ky0[] ky0VarArr, rtb rtbVar, int i, TLRPC.TL_messages_checkChatInvite tL_messages_checkChatInvite) {
        this.a = (byte) 11;
        this.c = a61Var;
        this.d = ky0VarArr;
        this.e = rtbVar;
        this.b = i;
        this.f = tL_messages_checkChatInvite;
    }

    public /* synthetic */ cv0(ndb ndbVar, Object obj, ArrayList arrayList, boolean[] zArr, int i) {
        this.a = (byte) 14;
        this.c = ndbVar;
        this.d = obj;
        this.e = arrayList;
        this.f = zArr;
        this.b = i;
    }

    public /* synthetic */ cv0(KeyEvent.Callback callback, Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = callback;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.f = obj3;
    }

    public /* synthetic */ cv0(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ cv0(LaunchActivity launchActivity, int i, pd pdVar, nk5 nk5Var, String str) {
        this.a = (byte) 7;
        this.c = launchActivity;
        this.b = i;
        this.e = pdVar;
        this.f = nk5Var;
        this.d = str;
    }

    public /* synthetic */ cv0(LaunchActivity launchActivity, Object obj, Object obj2, int i, String str, byte b) {
        this.a = b;
        this.c = launchActivity;
        this.e = obj;
        this.f = obj2;
        this.b = i;
        this.d = str;
    }
}
