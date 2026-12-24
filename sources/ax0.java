// default package

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_checkChatInvite;
import org.telegram.tlgen.TLMethod_stickers_addStickerToSet;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ax0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ax0(f81 f81Var, i01[] i01VarArr, int i, TLObject tLObject, String str) {
        this.a = (byte) 12;
        this.c = f81Var;
        this.e = i01VarArr;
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
                cn.g3(new rv((my0) obj4, (String) obj, tLObject, tL_error, this.b, (hy0) obj2, (jy0) obj3));
                break;
            case 1:
                cn.g3(new pg(tLObject, this.b, (ef) obj4, (Context) obj, (h8c) obj2, (to5) obj3));
                break;
            case 2:
                cn.g3(new pg(obj4, this.b, tLObject, obj, obj2, obj3, (byte) 5));
                break;
            case 3:
                cn.g3(new rv(tL_error, tLObject, (ArrayList) obj4, this.b, (AtomicInteger) obj, (ArrayList) obj2, (jr1) obj3));
                break;
            case 4:
                cn.g3(new rv((ef) obj4, (l31) obj, tLObject, this.b, (Activity) obj2, (TLRPC.TL_inputGroupCallSlug) obj3, tL_error));
                break;
            case 5:
                String str = LaunchActivity.J1;
                cn.g3(new rv((f38) obj4, tLObject, obj2, (TLObject) tL_error, obj3, this.b, (String) obj, (byte) 11));
                break;
            case 6:
                String str2 = LaunchActivity.J1;
                cn.g3(new rv((LaunchActivity) obj4, tL_error, tLObject, (TLRPC.TL_inputInvoiceSlug) obj2, (pc6) obj3, this.b, (String) obj));
                break;
            case 7:
                String str3 = LaunchActivity.J1;
                cn.g3(new rv((LaunchActivity) obj4, tL_error, tLObject, this.b, (ef) obj2, (pc6) obj3, (String) obj));
                break;
            case 8:
                cn.g3(new rv((ye7) obj4, this.b, (ArrayList) obj, (mv6) obj2, tL_error, tLObject, (pq7) obj3));
                break;
            case 9:
                cn.g3(new pg((Object) tLObject, this.b, (TLObject) obj4, obj, obj2, obj3, (byte) 9));
                break;
            case 10:
                cn.g3(new pg(obj4, obj, this.b, (Object) tLObject, obj2, obj3, (byte) 10));
                break;
            case 11:
                cn.g3(new pg((f81) obj4, tLObject, (i01[]) obj, (h8c) obj2, this.b, (TLMethod_messages_checkChatInvite) obj3));
                break;
            case 12:
                cn.g3(new fl7(obj4, obj2, this.b, obj3, obj, (byte) 29));
                break;
            case 13:
                cn.g3(new rv((ef) obj4, tLObject, this.b, (TLRPC.Document) obj, tL_error, this.e, (TLMethod_stickers_addStickerToSet) obj3));
                break;
            default:
                cn.g3(new pg((trb) obj4, tLObject, this.d, (ArrayList) obj2, (boolean[]) obj3, this.b));
                break;
        }
    }

    public /* synthetic */ ax0(int i, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ ax0(f81 f81Var, i01[] i01VarArr, h8c h8cVar, int i, TLMethod_messages_checkChatInvite tLMethod_messages_checkChatInvite) {
        this.a = (byte) 11;
        this.c = f81Var;
        this.d = i01VarArr;
        this.e = h8cVar;
        this.b = i;
        this.f = tLMethod_messages_checkChatInvite;
    }

    public /* synthetic */ ax0(trb trbVar, Object obj, ArrayList arrayList, boolean[] zArr, int i) {
        this.a = (byte) 14;
        this.c = trbVar;
        this.d = obj;
        this.e = arrayList;
        this.f = zArr;
        this.b = i;
    }

    public /* synthetic */ ax0(KeyEvent.Callback callback, Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = callback;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.f = obj3;
    }

    public /* synthetic */ ax0(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ ax0(LaunchActivity launchActivity, int i, ef efVar, pc6 pc6Var, String str) {
        this.a = (byte) 7;
        this.c = launchActivity;
        this.b = i;
        this.e = efVar;
        this.f = pc6Var;
        this.d = str;
    }

    public /* synthetic */ ax0(LaunchActivity launchActivity, Object obj, Object obj2, int i, String str, byte b) {
        this.a = b;
        this.c = launchActivity;
        this.e = obj;
        this.f = obj2;
        this.b = i;
        this.d = str;
    }
}
