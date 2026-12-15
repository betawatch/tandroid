// default package

import android.util.Log;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class uj1 extends fqb implements jw4 {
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
                uj1 uj1Var3 = new uj1((pda) obj2, qz2Var, (byte) 2);
                uj1Var3.c = obj;
                return uj1Var3;
            case 3:
                uj1 uj1Var4 = new uj1((List) obj2, qz2Var, (byte) 3);
                uj1Var4.c = obj;
                return uj1Var4;
            case 4:
                return new uj1((jw4) this.c, (f93) obj2, qz2Var, (byte) 4);
            case 5:
                uj1 uj1Var5 = new uj1((jb3) obj2, qz2Var, (byte) 5);
                uj1Var5.c = obj;
                return uj1Var5;
            case 6:
                return new uj1((q16) this.c, (vv4) obj2, qz2Var, (byte) 6);
            case 7:
                uj1 uj1Var6 = new uj1((cj9) obj2, qz2Var, (byte) 7);
                uj1Var6.c = obj;
                return uj1Var6;
            default:
                uj1 uj1Var7 = new uj1((lq4) obj2, qz2Var, (byte) 8);
                uj1Var7.c = obj;
                return uj1Var7;
        }
    }

    @Override // jw4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        qjc qjcVar = qjc.a;
        switch (b) {
            case 0:
                return ((uj1) create((qx8) obj, (qz2) obj2)).invokeSuspend(qjcVar);
            case 1:
                return ((uj1) create((lq4) obj, (qz2) obj2)).invokeSuspend(qjcVar);
            case 2:
                return ((uj1) create((l03) obj, (qz2) obj2)).invokeSuspend(qjcVar);
            case 3:
                return ((uj1) create((ma3) obj, (qz2) obj2)).invokeSuspend(qjcVar);
            case 4:
                return ((uj1) create((l03) obj, (qz2) obj2)).invokeSuspend(qjcVar);
            case 5:
                return ((uj1) create((s97) obj, (qz2) obj2)).invokeSuspend(qjcVar);
            case 6:
                return ((uj1) create((l03) obj, (qz2) obj2)).invokeSuspend(qjcVar);
            case 7:
                return ((uj1) create((JSONObject) obj, (qz2) obj2)).invokeSuspend(qjcVar);
            default:
                return ((uj1) create(obj, (qz2) obj2)).invokeSuspend(qjcVar);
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
        Object dn9Var;
        Object a;
        Boolean bool;
        Double d;
        Integer num;
        Integer num2;
        Double d2;
        Boolean bool2;
        byte b = this.a;
        Object obj2 = qjc.a;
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
                        e9f.b(obj);
                        return obj2;
                    }
                    vrb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                e9f.b(obj);
                qx8 qx8Var = (qx8) this.c;
                vj1 vj1Var = (vj1) obj3;
                this.b = true;
                switch (vj1Var.d) {
                    case 0:
                        invoke = ((va3) vj1Var.e).invoke(qx8Var, this);
                        break;
                    default:
                        invoke = ((kq4) vj1Var.e).g(new gha(qx8Var), this);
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
                        e9f.b(obj);
                        return obj2;
                    }
                    vrb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                e9f.b(obj);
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
                        e9f.b(obj);
                        pda pdaVar = (pda) obj3;
                        this.b = true;
                        if (pdaVar.a(this, obj2) == m03Var) {
                            return m03Var;
                        }
                    } else {
                        if (!z3) {
                            vrb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        e9f.b(obj);
                    }
                    dn9Var = obj2;
                } catch (Throwable th) {
                    dn9Var = new dn9(th);
                }
                if (dn9Var instanceof dn9) {
                    obj2 = new zk1(fn9.a(dn9Var));
                }
                return new bl1(obj2);
            case 3:
                boolean z4 = this.b;
                if (!z4) {
                    e9f.b(obj);
                    ma3 ma3Var = (ma3) this.c;
                    this.b = true;
                    return pr6.c.P((List) obj3, ma3Var, this) == m03Var ? m03Var : obj2;
                }
                if (z4) {
                    e9f.b(obj);
                    return obj2;
                }
                vrb.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                boolean z5 = this.b;
                if (z5) {
                    if (z5) {
                        e9f.b(obj);
                        return obj;
                    }
                    vrb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                e9f.b(obj);
                jw4 jw4Var = (jw4) this.c;
                Object obj4 = ((f93) obj3).b;
                this.b = true;
                Object invoke2 = jw4Var.invoke(obj4, this);
                return invoke2 == m03Var ? m03Var : invoke2;
            case 5:
                boolean z6 = this.b;
                if (!z6) {
                    e9f.b(obj);
                    s97 s97Var = (s97) this.c;
                    this.b = true;
                    return ((jb3) obj3).d(s97Var, this) == m03Var ? m03Var : obj2;
                }
                if (z6) {
                    e9f.b(obj);
                    return obj2;
                }
                vrb.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                q16 q16Var = (q16) this.c;
                ThreadLocal threadLocal = q16Var.b;
                boolean z7 = this.b;
                try {
                    if (z7) {
                        if (!z7) {
                            vrb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        e9f.b(obj);
                        a = obj;
                        return (gq7) a;
                    }
                    e9f.b(obj);
                    Object obj5 = threadLocal.get();
                    Boolean bool3 = Boolean.TRUE;
                    if (gy5.a(obj5, bool3)) {
                        vrb.b("Don't call JavaDataStorage.edit() from within an existing edit() callback.\nThis causes deadlocks, and is generally indicative of a code smell.\nInstead, either pass around the initial `MutablePreferences` instance, or don't do everything in a single callback. ");
                        return null;
                    }
                    threadLocal.set(bool3);
                    us8 us8Var = q16Var.c;
                    ra3 ra3Var = new ra3((vv4) obj3, num3, (byte) 2);
                    this.b = true;
                    a = us8Var.a(new ts8(ra3Var, num3, b2), this);
                    if (a == m03Var) {
                        return m03Var;
                    }
                    return (gq7) a;
                } finally {
                    threadLocal.set(Boolean.FALSE);
                }
                threadLocal.set(Boolean.FALSE);
            case 7:
                cj9 cj9Var = (cj9) obj3;
                boolean z8 = this.b;
                if (z8) {
                    if (z8) {
                        e9f.b(obj);
                        return obj2;
                    }
                    vrb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                e9f.b(obj);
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
                                    d5e.a(Log.e("FirebaseSessions", "Error parsing the configs remotely fetched: ", e));
                                    num = num2;
                                    d = d2;
                                    bool = bool2;
                                    num3 = num4;
                                    gla glaVar = cj9Var.e;
                                    if (num3 == 0) {
                                    }
                                    cj9Var.a.getClass();
                                    tia tiaVar = new tia(bool, d, num, new Integer(r4), new Long(d2c.a().c));
                                    this.b = true;
                                    if (glaVar.c(tiaVar, this) != m03Var) {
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
                gla glaVar2 = cj9Var.e;
                int intValue = num3 == 0 ? num3.intValue() : cj9.g;
                cj9Var.a.getClass();
                tia tiaVar2 = new tia(bool, d, num, new Integer(intValue), new Long(d2c.a().c));
                this.b = true;
                return glaVar2.c(tiaVar2, this) != m03Var ? m03Var : obj2;
            default:
                boolean z9 = this.b;
                if (!z9) {
                    e9f.b(obj);
                    Object obj7 = this.c;
                    this.b = true;
                    return ((lq4) obj3).c(obj7, this) == m03Var ? m03Var : obj2;
                }
                if (z9) {
                    e9f.b(obj);
                    return obj2;
                }
                vrb.b("call to 'resume' before 'invoke' with coroutine");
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
