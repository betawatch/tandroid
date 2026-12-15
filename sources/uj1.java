// default package

import android.util.Log;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class uj1 extends dqb implements hw4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uj1(Object obj, Object obj2, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                uj1 uj1Var = new uj1((vj1) obj2, qz2Var, (byte) 0);
                uj1Var.c = obj;
                return uj1Var;
            case 1:
                uj1 uj1Var2 = new uj1((vj1) obj2, qz2Var, (byte) 1);
                uj1Var2.c = obj;
                return uj1Var2;
            case 2:
                uj1 uj1Var3 = new uj1((nda) obj2, qz2Var, (byte) 2);
                uj1Var3.c = obj;
                return uj1Var3;
            case 3:
                uj1 uj1Var4 = new uj1((List) obj2, qz2Var, (byte) 3);
                uj1Var4.c = obj;
                return uj1Var4;
            case 4:
                return new uj1((hw4) this.c, (f93) obj2, qz2Var, (byte) 4);
            case 5:
                uj1 uj1Var5 = new uj1((jb3) obj2, qz2Var, (byte) 5);
                uj1Var5.c = obj;
                return uj1Var5;
            case 6:
                return new uj1((o16) this.c, (tv4) obj2, qz2Var, (byte) 6);
            case 7:
                uj1 uj1Var6 = new uj1((aj9) obj2, qz2Var, (byte) 7);
                uj1Var6.c = obj;
                return uj1Var6;
            default:
                uj1 uj1Var7 = new uj1((lq4) obj2, qz2Var, (byte) 8);
                uj1Var7.c = obj;
                return uj1Var7;
        }
    }

    @Override // hw4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        ojc ojcVar = ojc.a;
        switch (b) {
            case 0:
                return ((uj1) create((ox8) obj, (qz2) obj2)).invokeSuspend(ojcVar);
            case 1:
                return ((uj1) create((lq4) obj, (qz2) obj2)).invokeSuspend(ojcVar);
            case 2:
                return ((uj1) create((l03) obj, (qz2) obj2)).invokeSuspend(ojcVar);
            case 3:
                return ((uj1) create((ma3) obj, (qz2) obj2)).invokeSuspend(ojcVar);
            case 4:
                return ((uj1) create((l03) obj, (qz2) obj2)).invokeSuspend(ojcVar);
            case 5:
                return ((uj1) create((q97) obj, (qz2) obj2)).invokeSuspend(ojcVar);
            case 6:
                return ((uj1) create((l03) obj, (qz2) obj2)).invokeSuspend(ojcVar);
            case 7:
                return ((uj1) create((JSONObject) obj, (qz2) obj2)).invokeSuspend(ojcVar);
            default:
                return ((uj1) create(obj, (qz2) obj2)).invokeSuspend(ojcVar);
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
    /* JADX WARN: Type inference failed for: r7v0, types: [qz2] */
    /* JADX WARN: Type inference failed for: r7v7 */
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object invoke;
        Object bn9Var;
        Object a;
        Boolean bool;
        Double d;
        Integer num;
        Integer num2;
        Double d2;
        Boolean bool2;
        byte b = this.a;
        Object obj2 = ojc.a;
        Object obj3 = this.d;
        byte b2 = 1;
        m03 m03Var = m03.a;
        Integer num3 = 0;
        r7 = null;
        Integer num4 = null;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        c9f.b(obj);
                        return obj2;
                    }
                    trb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                c9f.b(obj);
                ox8 ox8Var = (ox8) this.c;
                vj1 vj1Var = (vj1) obj3;
                this.b = true;
                switch (vj1Var.d) {
                    case 0:
                        invoke = ((va3) vj1Var.e).invoke(ox8Var, this);
                        break;
                    default:
                        invoke = ((kq4) vj1Var.e).g(new eha(ox8Var), this);
                        if (invoke != m03Var) {
                            invoke = obj2;
                            break;
                        }
                        break;
                }
                return invoke == m03Var ? m03Var : obj2;
            case 1:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        c9f.b(obj);
                        return obj2;
                    }
                    trb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                c9f.b(obj);
                lq4 lq4Var = (lq4) this.c;
                this.b = true;
                Object g = ((kq4) ((vj1) obj3).e).g(lq4Var, this);
                if (g != m03Var) {
                    g = obj2;
                }
                return g == m03Var ? m03Var : obj2;
            case 2:
                boolean z3 = this.b;
                try {
                    if (!z3) {
                        c9f.b(obj);
                        nda ndaVar = (nda) obj3;
                        this.b = true;
                        if (ndaVar.a(this, obj2) == m03Var) {
                            return m03Var;
                        }
                    } else {
                        if (!z3) {
                            trb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        c9f.b(obj);
                    }
                    bn9Var = obj2;
                } catch (Throwable th) {
                    bn9Var = new bn9(th);
                }
                if (bn9Var instanceof bn9) {
                    obj2 = new zk1(dn9.a(bn9Var));
                }
                return new bl1(obj2);
            case 3:
                boolean z4 = this.b;
                if (!z4) {
                    c9f.b(obj);
                    ma3 ma3Var = (ma3) this.c;
                    this.b = true;
                    return nr6.c.P((List) obj3, ma3Var, this) == m03Var ? m03Var : obj2;
                }
                if (z4) {
                    c9f.b(obj);
                    return obj2;
                }
                trb.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                boolean z5 = this.b;
                if (z5) {
                    if (z5) {
                        c9f.b(obj);
                        return obj;
                    }
                    trb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                c9f.b(obj);
                hw4 hw4Var = (hw4) this.c;
                Object obj4 = ((f93) obj3).b;
                this.b = true;
                Object invoke2 = hw4Var.invoke(obj4, this);
                return invoke2 == m03Var ? m03Var : invoke2;
            case 5:
                boolean z6 = this.b;
                if (!z6) {
                    c9f.b(obj);
                    q97 q97Var = (q97) this.c;
                    this.b = true;
                    return ((jb3) obj3).d(q97Var, this) == m03Var ? m03Var : obj2;
                }
                if (z6) {
                    c9f.b(obj);
                    return obj2;
                }
                trb.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                o16 o16Var = (o16) this.c;
                ThreadLocal threadLocal = o16Var.b;
                boolean z7 = this.b;
                try {
                    if (z7) {
                        if (!z7) {
                            trb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        c9f.b(obj);
                        a = obj;
                        return (eq7) a;
                    }
                    c9f.b(obj);
                    Object obj5 = threadLocal.get();
                    Boolean bool3 = Boolean.TRUE;
                    if (ey5.a(obj5, bool3)) {
                        trb.b("Don't call JavaDataStorage.edit() from within an existing edit() callback.\nThis causes deadlocks, and is generally indicative of a code smell.\nInstead, either pass around the initial `MutablePreferences` instance, or don't do everything in a single callback. ");
                        return null;
                    }
                    threadLocal.set(bool3);
                    ss8 ss8Var = o16Var.c;
                    ra3 ra3Var = new ra3((tv4) obj3, num3, (byte) 2);
                    this.b = true;
                    a = ss8Var.a(new rs8(ra3Var, num3, b2), this);
                    if (a == m03Var) {
                        return m03Var;
                    }
                    return (eq7) a;
                } finally {
                    threadLocal.set(Boolean.FALSE);
                }
                threadLocal.set(Boolean.FALSE);
            case 7:
                aj9 aj9Var = (aj9) obj3;
                boolean z8 = this.b;
                if (z8) {
                    if (z8) {
                        c9f.b(obj);
                        return obj2;
                    }
                    trb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                c9f.b(obj);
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
                                    b5e.a(Log.e("FirebaseSessions", "Error parsing the configs remotely fetched: ", e));
                                    num = num2;
                                    d = d2;
                                    bool = bool2;
                                    num3 = num4;
                                    ela elaVar = aj9Var.e;
                                    if (num3 == 0) {
                                    }
                                    aj9Var.a.getClass();
                                    ria riaVar = new ria(bool, d, num, new Integer(r4), new Long(b2c.a().c));
                                    this.b = true;
                                    if (elaVar.c(riaVar, this) != m03Var) {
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
                ela elaVar2 = aj9Var.e;
                int intValue = num3 == 0 ? num3.intValue() : aj9.g;
                aj9Var.a.getClass();
                ria riaVar2 = new ria(bool, d, num, new Integer(intValue), new Long(b2c.a().c));
                this.b = true;
                return elaVar2.c(riaVar2, this) != m03Var ? m03Var : obj2;
            default:
                boolean z9 = this.b;
                if (!z9) {
                    c9f.b(obj);
                    Object obj7 = this.c;
                    this.b = true;
                    return ((lq4) obj3).c(obj7, this) == m03Var ? m03Var : obj2;
                }
                if (z9) {
                    c9f.b(obj);
                    return obj2;
                }
                trb.b("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uj1(Object obj, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.d = obj;
    }
}
