// default package

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gv0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ gv0(e61 e61Var, ny0[] ny0VarArr, int i, TLObject tLObject, String str) {
        this.a = (byte) 12;
        this.c = e61Var;
        this.e = ny0VarArr;
        this.b = i;
        this.f = tLObject;
        this.d = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.e;
        Object obj3 = this.f;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                pm.h3(new cv((sw0) obj4, (String) obj, tLObject, bvbVar, this.b, (ow0) obj2, (qw0) obj3));
                break;
            case 1:
                pm.h3(new ug(tLObject, this.b, (bf) obj4, (Context) obj, (ave) obj2, (ge5) obj3));
                break;
            case 2:
                pm.h3(new ug(obj4, this.b, tLObject, obj, obj2, obj3, (byte) 5));
                break;
            case 3:
                pm.h3(new cv(bvbVar, tLObject, (ArrayList) obj4, this.b, (AtomicInteger) obj, (ArrayList) obj2, (jo1) obj3));
                break;
            case 4:
                pm.h3(new cv((bf) obj4, (o11) obj, tLObject, this.b, (Activity) obj2, (m0c) obj3, bvbVar));
                break;
            case 5:
                String str = LaunchActivity.I1;
                pm.h3(new cv((fq7) obj4, tLObject, obj2, (TLObject) bvbVar, obj3, this.b, (String) obj, (byte) 9));
                break;
            case 6:
                String str2 = LaunchActivity.I1;
                pm.h3(new cv((LaunchActivity) obj4, bvbVar, tLObject, (t0c) obj2, (y06) obj3, this.b, (String) obj));
                break;
            case 7:
                String str3 = LaunchActivity.I1;
                pm.h3(new cv((LaunchActivity) obj4, bvbVar, tLObject, this.b, (bf) obj2, (y06) obj3, (String) obj));
                break;
            case 8:
                pm.h3(new cv((q27) obj4, this.b, (ArrayList) obj, (xj6) obj2, bvbVar, tLObject, (rd7) obj3));
                break;
            case 9:
                pm.h3(new ug((Object) tLObject, this.b, (TLObject) obj4, obj, obj2, obj3, (byte) 9));
                break;
            case 10:
                pm.h3(new ug(obj4, obj, this.b, (Object) tLObject, obj2, obj3, (byte) 10));
                break;
            case 11:
                pm.h3(new ug((e61) obj4, tLObject, (ny0[]) obj, (ave) obj2, this.b, (r7e) obj3));
                break;
            case 12:
                pm.h3(new h87(obj4, obj2, this.b, obj3, obj, (byte) 29));
                break;
            case 13:
                pm.h3(new cv((bf) obj4, tLObject, this.b, (dsb) obj, bvbVar, this.e, (wle) obj3));
                break;
            default:
                pm.h3(new ug((m5b) obj4, tLObject, this.d, (ArrayList) obj2, (boolean[]) obj3, this.b));
                break;
        }
    }

    public /* synthetic */ gv0(int i, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ gv0(e61 e61Var, ny0[] ny0VarArr, ave aveVar, int i, r7e r7eVar) {
        this.a = (byte) 11;
        this.c = e61Var;
        this.d = ny0VarArr;
        this.e = aveVar;
        this.b = i;
        this.f = r7eVar;
    }

    public /* synthetic */ gv0(m5b m5bVar, Object obj, ArrayList arrayList, boolean[] zArr, int i) {
        this.a = (byte) 14;
        this.c = m5bVar;
        this.d = obj;
        this.e = arrayList;
        this.f = zArr;
        this.b = i;
    }

    public /* synthetic */ gv0(KeyEvent.Callback callback, Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = callback;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.f = obj3;
    }

    public /* synthetic */ gv0(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ gv0(LaunchActivity launchActivity, int i, bf bfVar, y06 y06Var, String str) {
        this.a = (byte) 7;
        this.c = launchActivity;
        this.b = i;
        this.e = bfVar;
        this.f = y06Var;
        this.d = str;
    }

    public /* synthetic */ gv0(LaunchActivity launchActivity, Object obj, Object obj2, int i, String str, byte b) {
        this.a = b;
        this.c = launchActivity;
        this.e = obj;
        this.f = obj2;
        this.b = i;
        this.d = str;
    }
}
