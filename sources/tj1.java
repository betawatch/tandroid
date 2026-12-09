// default package

import android.util.Log;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class tj1 extends lob implements tv4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tj1(Object obj, Object obj2, gz2 gz2Var, byte b) {
        super(2, gz2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // yg0
    public final gz2 create(Object obj, gz2 gz2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                tj1 tj1Var = new tj1((uj1) obj2, gz2Var, (byte) 0);
                tj1Var.c = obj;
                return tj1Var;
            case 1:
                tj1 tj1Var2 = new tj1((uj1) obj2, gz2Var, (byte) 1);
                tj1Var2.c = obj;
                return tj1Var2;
            case 2:
                tj1 tj1Var3 = new tj1((mca) obj2, gz2Var, (byte) 2);
                tj1Var3.c = obj;
                return tj1Var3;
            case 3:
                tj1 tj1Var4 = new tj1((List) obj2, gz2Var, (byte) 3);
                tj1Var4.c = obj;
                return tj1Var4;
            case 4:
                return new tj1((tv4) this.c, (t83) obj2, gz2Var, (byte) 4);
            case 5:
                tj1 tj1Var5 = new tj1((xa3) obj2, gz2Var, (byte) 5);
                tj1Var5.c = obj;
                return tj1Var5;
            case 6:
                return new tj1((r06) this.c, (fv4) obj2, gz2Var, (byte) 6);
            case 7:
                tj1 tj1Var6 = new tj1((di9) obj2, gz2Var, (byte) 7);
                tj1Var6.c = obj;
                return tj1Var6;
            default:
                tj1 tj1Var7 = new tj1((xp4) obj2, gz2Var, (byte) 8);
                tj1Var7.c = obj;
                return tj1Var7;
        }
    }

    @Override // tv4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        whc whcVar = whc.a;
        switch (b) {
            case 0:
                return ((tj1) create((tw8) obj, (gz2) obj2)).invokeSuspend(whcVar);
            case 1:
                return ((tj1) create((xp4) obj, (gz2) obj2)).invokeSuspend(whcVar);
            case 2:
                return ((tj1) create((b03) obj, (gz2) obj2)).invokeSuspend(whcVar);
            case 3:
                return ((tj1) create((aa3) obj, (gz2) obj2)).invokeSuspend(whcVar);
            case 4:
                return ((tj1) create((b03) obj, (gz2) obj2)).invokeSuspend(whcVar);
            case 5:
                return ((tj1) create((d97) obj, (gz2) obj2)).invokeSuspend(whcVar);
            case 6:
                return ((tj1) create((b03) obj, (gz2) obj2)).invokeSuspend(whcVar);
            case 7:
                return ((tj1) create((JSONObject) obj, (gz2) obj2)).invokeSuspend(whcVar);
            default:
                return ((tj1) create(obj, (gz2) obj2)).invokeSuspend(whcVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:174:0x0253, code lost:
    
        if (r0 == r6) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0260, code lost:
    
        r0 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x025e, code lost:
    
        if (r0 != r6) goto L147;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d5  */
    /* JADX WARN: Type inference failed for: r7v0, types: [gz2] */
    /* JADX WARN: Type inference failed for: r7v7 */
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object invoke;
        Object cm9Var;
        Object a;
        Boolean bool;
        Double d;
        Integer num;
        Integer num2;
        Double d2;
        Boolean bool2;
        byte b = this.a;
        Object obj2 = whc.a;
        Object obj3 = this.d;
        byte b2 = 1;
        c03 c03Var = c03.a;
        Integer num3 = 0;
        r7 = null;
        Integer num4 = null;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        f7f.b(obj);
                        return obj2;
                    }
                    bqb.d("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                f7f.b(obj);
                tw8 tw8Var = (tw8) this.c;
                uj1 uj1Var = (uj1) obj3;
                this.b = true;
                switch (uj1Var.d) {
                    case 0:
                        invoke = ((ja3) uj1Var.e).invoke(tw8Var, this);
                        break;
                    default:
                        invoke = ((wp4) uj1Var.e).i(new dga(tw8Var), this);
                        if (invoke != c03Var) {
                            invoke = obj2;
                            break;
                        }
                        break;
                }
                return invoke == c03Var ? c03Var : obj2;
            case 1:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        f7f.b(obj);
                        return obj2;
                    }
                    bqb.d("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                f7f.b(obj);
                xp4 xp4Var = (xp4) this.c;
                this.b = true;
                Object i = ((wp4) ((uj1) obj3).e).i(xp4Var, this);
                if (i != c03Var) {
                    i = obj2;
                }
                return i == c03Var ? c03Var : obj2;
            case 2:
                boolean z3 = this.b;
                try {
                    if (!z3) {
                        f7f.b(obj);
                        mca mcaVar = (mca) obj3;
                        this.b = true;
                        if (mcaVar.a(this, obj2) == c03Var) {
                            return c03Var;
                        }
                    } else {
                        if (!z3) {
                            bqb.d("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        f7f.b(obj);
                    }
                    cm9Var = obj2;
                } catch (Throwable th) {
                    cm9Var = new cm9(th);
                }
                if (cm9Var instanceof cm9) {
                    obj2 = new zk1(dm9.a(cm9Var));
                }
                return new bl1(obj2);
            case 3:
                boolean z4 = this.b;
                if (!z4) {
                    f7f.b(obj);
                    aa3 aa3Var = (aa3) this.c;
                    this.b = true;
                    return rq6.c.S((List) obj3, aa3Var, this) == c03Var ? c03Var : obj2;
                }
                if (z4) {
                    f7f.b(obj);
                    return obj2;
                }
                bqb.d("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                boolean z5 = this.b;
                if (z5) {
                    if (z5) {
                        f7f.b(obj);
                        return obj;
                    }
                    bqb.d("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                f7f.b(obj);
                tv4 tv4Var = (tv4) this.c;
                Object obj4 = ((t83) obj3).b;
                this.b = true;
                Object invoke2 = tv4Var.invoke(obj4, this);
                return invoke2 == c03Var ? c03Var : invoke2;
            case 5:
                boolean z6 = this.b;
                if (!z6) {
                    f7f.b(obj);
                    d97 d97Var = (d97) this.c;
                    this.b = true;
                    return ((xa3) obj3).d(d97Var, this) == c03Var ? c03Var : obj2;
                }
                if (z6) {
                    f7f.b(obj);
                    return obj2;
                }
                bqb.d("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                r06 r06Var = (r06) this.c;
                ThreadLocal threadLocal = r06Var.b;
                boolean z7 = this.b;
                try {
                    if (z7) {
                        if (!z7) {
                            bqb.d("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        f7f.b(obj);
                        a = obj;
                        return (rp7) a;
                    }
                    f7f.b(obj);
                    Object obj5 = threadLocal.get();
                    Boolean bool3 = Boolean.TRUE;
                    if (hx5.a(obj5, bool3)) {
                        bqb.d("Don't call JavaDataStorage.edit() from within an existing edit() callback.\nThis causes deadlocks, and is generally indicative of a code smell.\nInstead, either pass around the initial `MutablePreferences` instance, or don't do everything in a single callback. ");
                        return null;
                    }
                    threadLocal.set(bool3);
                    yr8 yr8Var = r06Var.c;
                    fa3 fa3Var = new fa3((fv4) obj3, num3, (byte) 2);
                    this.b = true;
                    a = yr8Var.a(new xr8(fa3Var, num3, b2), this);
                    if (a == c03Var) {
                        return c03Var;
                    }
                    return (rp7) a;
                } finally {
                    threadLocal.set(Boolean.FALSE);
                }
                threadLocal.set(Boolean.FALSE);
            case 7:
                di9 di9Var = (di9) obj3;
                boolean z8 = this.b;
                if (z8) {
                    if (z8) {
                        f7f.b(obj);
                        return obj2;
                    }
                    bqb.d("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                f7f.b(obj);
                JSONObject jSONObject = (JSONObject) this.c;
                Log.d("FirebaseSessions", "Fetched settings: " + jSONObject);
                if (jSONObject.has("app_quality")) {
                    Object obj6 = jSONObject.get("app_quality");
                    obj6.getClass();
                    JSONObject jSONObject2 = (JSONObject) obj6;
                    try {
                        bool2 = jSONObject2.has("sessions_enabled") ? (Boolean) jSONObject2.get("sessions_enabled") : null;
                        try {
                            d2 = jSONObject2.has("sampling_rate") ? (Double) jSONObject2.get("sampling_rate") : null;
                            try {
                                num2 = jSONObject2.has("session_timeout_seconds") ? (Integer) jSONObject2.get("session_timeout_seconds") : null;
                                try {
                                    if (jSONObject2.has("cache_duration")) {
                                        num4 = (Integer) jSONObject2.get("cache_duration");
                                    }
                                } catch (JSONException e) {
                                    e = e;
                                    e3e.a(Log.e("FirebaseSessions", "Error parsing the configs remotely fetched: ", e));
                                    num = num2;
                                    d = d2;
                                    bool = bool2;
                                    num3 = num4;
                                    xja xjaVar = di9Var.e;
                                    if (num3 == 0) {
                                    }
                                    di9Var.a.getClass();
                                    lha lhaVar = new lha(bool, d, num, new Integer(r4), new Long(g0c.a().c));
                                    this.b = true;
                                    if (xjaVar.c(lhaVar, this) != c03Var) {
                                    }
                                }
                            } catch (JSONException e2) {
                                e = e2;
                                num2 = null;
                            }
                        } catch (JSONException e3) {
                            e = e3;
                            num2 = null;
                            d2 = null;
                        }
                    } catch (JSONException e4) {
                        e = e4;
                        num2 = null;
                        d2 = null;
                        bool2 = null;
                    }
                    num = num2;
                    d = d2;
                    bool = bool2;
                    num3 = num4;
                } else {
                    bool = null;
                    d = null;
                    num = null;
                }
                xja xjaVar2 = di9Var.e;
                int intValue = num3 == 0 ? num3.intValue() : di9.g;
                di9Var.a.getClass();
                lha lhaVar2 = new lha(bool, d, num, new Integer(intValue), new Long(g0c.a().c));
                this.b = true;
                return xjaVar2.c(lhaVar2, this) != c03Var ? c03Var : obj2;
            default:
                boolean z9 = this.b;
                if (!z9) {
                    f7f.b(obj);
                    Object obj7 = this.c;
                    this.b = true;
                    return ((xp4) obj3).c(obj7, this) == c03Var ? c03Var : obj2;
                }
                if (z9) {
                    f7f.b(obj);
                    return obj2;
                }
                bqb.d("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tj1(Object obj, gz2 gz2Var, byte b) {
        super(2, gz2Var);
        this.a = b;
        this.d = obj;
    }
}
