// default package

import android.util.Log;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class rj1 extends lsb implements ow4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rj1(Object obj, Object obj2, nz2 nz2Var, byte b) {
        super(2, nz2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // yg0
    public final nz2 create(Object obj, nz2 nz2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                rj1 rj1Var = new rj1((sj1) obj2, nz2Var, (byte) 0);
                rj1Var.c = obj;
                return rj1Var;
            case 1:
                rj1 rj1Var2 = new rj1((sj1) obj2, nz2Var, (byte) 1);
                rj1Var2.c = obj;
                return rj1Var2;
            case 2:
                rj1 rj1Var3 = new rj1((lfa) obj2, nz2Var, (byte) 2);
                rj1Var3.c = obj;
                return rj1Var3;
            case 3:
                rj1 rj1Var4 = new rj1((List) obj2, nz2Var, (byte) 3);
                rj1Var4.c = obj;
                return rj1Var4;
            case 4:
                return new rj1((ow4) this.c, (a93) obj2, nz2Var, (byte) 4);
            case 5:
                rj1 rj1Var5 = new rj1((eb3) obj2, nz2Var, (byte) 5);
                rj1Var5.c = obj;
                return rj1Var5;
            case 6:
                return new rj1((b26) this.c, (aw4) obj2, nz2Var, (byte) 6);
            case 7:
                rj1 rj1Var6 = new rj1((xk9) obj2, nz2Var, (byte) 7);
                rj1Var6.c = obj;
                return rj1Var6;
            default:
                rj1 rj1Var7 = new rj1((kq4) obj2, nz2Var, (byte) 8);
                rj1Var7.c = obj;
                return rj1Var7;
        }
    }

    @Override // ow4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        emc emcVar = emc.a;
        switch (b) {
            case 0:
                return ((rj1) create((fz8) obj, (nz2) obj2)).invokeSuspend(emcVar);
            case 1:
                return ((rj1) create((kq4) obj, (nz2) obj2)).invokeSuspend(emcVar);
            case 2:
                return ((rj1) create((i03) obj, (nz2) obj2)).invokeSuspend(emcVar);
            case 3:
                return ((rj1) create((ha3) obj, (nz2) obj2)).invokeSuspend(emcVar);
            case 4:
                return ((rj1) create((i03) obj, (nz2) obj2)).invokeSuspend(emcVar);
            case 5:
                return ((rj1) create((ua7) obj, (nz2) obj2)).invokeSuspend(emcVar);
            case 6:
                return ((rj1) create((i03) obj, (nz2) obj2)).invokeSuspend(emcVar);
            case 7:
                return ((rj1) create((JSONObject) obj, (nz2) obj2)).invokeSuspend(emcVar);
            default:
                return ((rj1) create(obj, (nz2) obj2)).invokeSuspend(emcVar);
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
    /* JADX WARN: Type inference failed for: r7v0, types: [nz2] */
    /* JADX WARN: Type inference failed for: r7v7 */
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object invoke;
        Object ap9Var;
        Object a;
        Boolean bool;
        Double d;
        Integer num;
        Integer num2;
        Double d2;
        Boolean bool2;
        byte b = this.a;
        Object obj2 = emc.a;
        Object obj3 = this.d;
        byte b2 = 1;
        j03 j03Var = j03.a;
        Integer num3 = 0;
        r7 = null;
        Integer num4 = null;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        jcf.b(obj);
                        return obj2;
                    }
                    cub.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jcf.b(obj);
                fz8 fz8Var = (fz8) this.c;
                sj1 sj1Var = (sj1) obj3;
                this.b = true;
                switch (sj1Var.d) {
                    case 0:
                        invoke = ((qa3) sj1Var.e).invoke(fz8Var, this);
                        break;
                    default:
                        invoke = ((jq4) sj1Var.e).e(new cja(fz8Var), this);
                        if (invoke != j03Var) {
                            invoke = obj2;
                            break;
                        }
                        break;
                }
                return invoke == j03Var ? j03Var : obj2;
            case 1:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        jcf.b(obj);
                        return obj2;
                    }
                    cub.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jcf.b(obj);
                kq4 kq4Var = (kq4) this.c;
                this.b = true;
                Object e = ((jq4) ((sj1) obj3).e).e(kq4Var, this);
                if (e != j03Var) {
                    e = obj2;
                }
                return e == j03Var ? j03Var : obj2;
            case 2:
                boolean z3 = this.b;
                try {
                    if (!z3) {
                        jcf.b(obj);
                        lfa lfaVar = (lfa) obj3;
                        this.b = true;
                        if (lfaVar.a(this, obj2) == j03Var) {
                            return j03Var;
                        }
                    } else {
                        if (!z3) {
                            cub.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        jcf.b(obj);
                    }
                    ap9Var = obj2;
                } catch (Throwable th) {
                    ap9Var = new ap9(th);
                }
                if (ap9Var instanceof ap9) {
                    obj2 = new wk1(bp9.a(ap9Var));
                }
                return new yk1(obj2);
            case 3:
                boolean z4 = this.b;
                if (!z4) {
                    jcf.b(obj);
                    ha3 ha3Var = (ha3) this.c;
                    this.b = true;
                    return sr6.c.R((List) obj3, ha3Var, this) == j03Var ? j03Var : obj2;
                }
                if (z4) {
                    jcf.b(obj);
                    return obj2;
                }
                cub.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                boolean z5 = this.b;
                if (z5) {
                    if (z5) {
                        jcf.b(obj);
                        return obj;
                    }
                    cub.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jcf.b(obj);
                ow4 ow4Var = (ow4) this.c;
                Object obj4 = ((a93) obj3).b;
                this.b = true;
                Object invoke2 = ow4Var.invoke(obj4, this);
                return invoke2 == j03Var ? j03Var : invoke2;
            case 5:
                boolean z6 = this.b;
                if (!z6) {
                    jcf.b(obj);
                    ua7 ua7Var = (ua7) this.c;
                    this.b = true;
                    return ((eb3) obj3).d(ua7Var, this) == j03Var ? j03Var : obj2;
                }
                if (z6) {
                    jcf.b(obj);
                    return obj2;
                }
                cub.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                b26 b26Var = (b26) this.c;
                ThreadLocal threadLocal = b26Var.b;
                boolean z7 = this.b;
                try {
                    if (z7) {
                        if (!z7) {
                            cub.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        jcf.b(obj);
                        a = obj;
                        return (ir7) a;
                    }
                    jcf.b(obj);
                    Object obj5 = threadLocal.get();
                    Boolean bool3 = Boolean.TRUE;
                    if (ry5.a(obj5, bool3)) {
                        cub.b("Don't call JavaDataStorage.edit() from within an existing edit() callback.\nThis causes deadlocks, and is generally indicative of a code smell.\nInstead, either pass around the initial `MutablePreferences` instance, or don't do everything in a single callback. ");
                        return null;
                    }
                    threadLocal.set(bool3);
                    ku8 ku8Var = b26Var.c;
                    ma3 ma3Var = new ma3((aw4) obj3, num3, (byte) 2);
                    this.b = true;
                    a = ku8Var.a(new ju8(ma3Var, num3, b2), this);
                    if (a == j03Var) {
                        return j03Var;
                    }
                    return (ir7) a;
                } finally {
                    threadLocal.set(Boolean.FALSE);
                }
                threadLocal.set(Boolean.FALSE);
            case 7:
                xk9 xk9Var = (xk9) obj3;
                boolean z8 = this.b;
                if (z8) {
                    if (z8) {
                        jcf.b(obj);
                        return obj2;
                    }
                    cub.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jcf.b(obj);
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
                                } catch (JSONException e2) {
                                    e = e2;
                                    c8e.a(Log.e("FirebaseSessions", "Error parsing the configs remotely fetched: ", e));
                                    num = num2;
                                    d = d2;
                                    bool = bool2;
                                    num3 = num4;
                                    fna fnaVar = xk9Var.e;
                                    if (num3 == 0) {
                                    }
                                    xk9Var.a.getClass();
                                    pka pkaVar = new pka(bool, d, num, new Integer(r4), new Long(q4c.a().c));
                                    this.b = true;
                                    if (fnaVar.c(pkaVar, this) != j03Var) {
                                    }
                                }
                            } catch (JSONException e3) {
                                e = e3;
                                num2 = null;
                            }
                        } catch (JSONException e4) {
                            e = e4;
                            num2 = null;
                            d2 = null;
                        }
                    } catch (JSONException e5) {
                        e = e5;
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
                fna fnaVar2 = xk9Var.e;
                int intValue = num3 == 0 ? num3.intValue() : xk9.g;
                xk9Var.a.getClass();
                pka pkaVar2 = new pka(bool, d, num, new Integer(intValue), new Long(q4c.a().c));
                this.b = true;
                return fnaVar2.c(pkaVar2, this) != j03Var ? j03Var : obj2;
            default:
                boolean z9 = this.b;
                if (!z9) {
                    jcf.b(obj);
                    Object obj7 = this.c;
                    this.b = true;
                    return ((kq4) obj3).c(obj7, this) == j03Var ? j03Var : obj2;
                }
                if (z9) {
                    jcf.b(obj);
                    return obj2;
                }
                cub.b("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rj1(Object obj, nz2 nz2Var, byte b) {
        super(2, nz2Var);
        this.a = b;
        this.d = obj;
    }
}
