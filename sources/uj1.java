// default package

import android.util.Log;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class uj1 extends spb implements ew4 {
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
                uj1 uj1Var3 = new uj1((jda) obj2, qz2Var, (byte) 2);
                uj1Var3.c = obj;
                return uj1Var3;
            case 3:
                uj1 uj1Var4 = new uj1((List) obj2, qz2Var, (byte) 3);
                uj1Var4.c = obj;
                return uj1Var4;
            case 4:
                return new uj1((ew4) this.c, (f93) obj2, qz2Var, (byte) 4);
            case 5:
                uj1 uj1Var5 = new uj1((jb3) obj2, qz2Var, (byte) 5);
                uj1Var5.c = obj;
                return uj1Var5;
            case 6:
                return new uj1((l16) this.c, (qv4) obj2, qz2Var, (byte) 6);
            case 7:
                uj1 uj1Var6 = new uj1((wi9) obj2, qz2Var, (byte) 7);
                uj1Var6.c = obj;
                return uj1Var6;
            default:
                uj1 uj1Var7 = new uj1((iq4) obj2, qz2Var, (byte) 8);
                uj1Var7.c = obj;
                return uj1Var7;
        }
    }

    @Override // ew4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fjc fjcVar = fjc.a;
        switch (b) {
            case 0:
                return ((uj1) create((kx8) obj, (qz2) obj2)).invokeSuspend(fjcVar);
            case 1:
                return ((uj1) create((iq4) obj, (qz2) obj2)).invokeSuspend(fjcVar);
            case 2:
                return ((uj1) create((l03) obj, (qz2) obj2)).invokeSuspend(fjcVar);
            case 3:
                return ((uj1) create((ma3) obj, (qz2) obj2)).invokeSuspend(fjcVar);
            case 4:
                return ((uj1) create((l03) obj, (qz2) obj2)).invokeSuspend(fjcVar);
            case 5:
                return ((uj1) create((m97) obj, (qz2) obj2)).invokeSuspend(fjcVar);
            case 6:
                return ((uj1) create((l03) obj, (qz2) obj2)).invokeSuspend(fjcVar);
            case 7:
                return ((uj1) create((JSONObject) obj, (qz2) obj2)).invokeSuspend(fjcVar);
            default:
                return ((uj1) create(obj, (qz2) obj2)).invokeSuspend(fjcVar);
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
        Object xm9Var;
        Object a;
        Boolean bool;
        Double d;
        Integer num;
        Integer num2;
        Double d2;
        Boolean bool2;
        byte b = this.a;
        Object obj2 = fjc.a;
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
                        q8f.b(obj);
                        return obj2;
                    }
                    irb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                q8f.b(obj);
                kx8 kx8Var = (kx8) this.c;
                vj1 vj1Var = (vj1) obj3;
                this.b = true;
                switch (vj1Var.d) {
                    case 0:
                        invoke = ((va3) vj1Var.e).invoke(kx8Var, this);
                        break;
                    default:
                        invoke = ((hq4) vj1Var.e).g(new aha(kx8Var), this);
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
                        q8f.b(obj);
                        return obj2;
                    }
                    irb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                q8f.b(obj);
                iq4 iq4Var = (iq4) this.c;
                this.b = true;
                Object g = ((hq4) ((vj1) obj3).e).g(iq4Var, this);
                if (g != m03Var) {
                    g = obj2;
                }
                return g == m03Var ? m03Var : obj2;
            case 2:
                boolean z3 = this.b;
                try {
                    if (!z3) {
                        q8f.b(obj);
                        jda jdaVar = (jda) obj3;
                        this.b = true;
                        if (jdaVar.a(this, obj2) == m03Var) {
                            return m03Var;
                        }
                    } else {
                        if (!z3) {
                            irb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        q8f.b(obj);
                    }
                    xm9Var = obj2;
                } catch (Throwable th) {
                    xm9Var = new xm9(th);
                }
                if (xm9Var instanceof xm9) {
                    obj2 = new zk1(zm9.a(xm9Var));
                }
                return new bl1(obj2);
            case 3:
                boolean z4 = this.b;
                if (!z4) {
                    q8f.b(obj);
                    ma3 ma3Var = (ma3) this.c;
                    this.b = true;
                    return kr6.c.P((List) obj3, ma3Var, this) == m03Var ? m03Var : obj2;
                }
                if (z4) {
                    q8f.b(obj);
                    return obj2;
                }
                irb.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                boolean z5 = this.b;
                if (z5) {
                    if (z5) {
                        q8f.b(obj);
                        return obj;
                    }
                    irb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                q8f.b(obj);
                ew4 ew4Var = (ew4) this.c;
                Object obj4 = ((f93) obj3).b;
                this.b = true;
                Object invoke2 = ew4Var.invoke(obj4, this);
                return invoke2 == m03Var ? m03Var : invoke2;
            case 5:
                boolean z6 = this.b;
                if (!z6) {
                    q8f.b(obj);
                    m97 m97Var = (m97) this.c;
                    this.b = true;
                    return ((jb3) obj3).d(m97Var, this) == m03Var ? m03Var : obj2;
                }
                if (z6) {
                    q8f.b(obj);
                    return obj2;
                }
                irb.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                l16 l16Var = (l16) this.c;
                ThreadLocal threadLocal = l16Var.b;
                boolean z7 = this.b;
                try {
                    if (z7) {
                        if (!z7) {
                            irb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        q8f.b(obj);
                        a = obj;
                        return (aq7) a;
                    }
                    q8f.b(obj);
                    Object obj5 = threadLocal.get();
                    Boolean bool3 = Boolean.TRUE;
                    if (by5.a(obj5, bool3)) {
                        irb.b("Don't call JavaDataStorage.edit() from within an existing edit() callback.\nThis causes deadlocks, and is generally indicative of a code smell.\nInstead, either pass around the initial `MutablePreferences` instance, or don't do everything in a single callback. ");
                        return null;
                    }
                    threadLocal.set(bool3);
                    os8 os8Var = l16Var.c;
                    ra3 ra3Var = new ra3((qv4) obj3, num3, (byte) 2);
                    this.b = true;
                    a = os8Var.a(new ns8(ra3Var, num3, b2), this);
                    if (a == m03Var) {
                        return m03Var;
                    }
                    return (aq7) a;
                } finally {
                    threadLocal.set(Boolean.FALSE);
                }
                threadLocal.set(Boolean.FALSE);
            case 7:
                wi9 wi9Var = (wi9) obj3;
                boolean z8 = this.b;
                if (z8) {
                    if (z8) {
                        q8f.b(obj);
                        return obj2;
                    }
                    irb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                q8f.b(obj);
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
                                    p4e.a(Log.e("FirebaseSessions", "Error parsing the configs remotely fetched: ", e));
                                    num = num2;
                                    d = d2;
                                    bool = bool2;
                                    num3 = num4;
                                    ala alaVar = wi9Var.e;
                                    if (num3 == 0) {
                                    }
                                    wi9Var.a.getClass();
                                    nia niaVar = new nia(bool, d, num, new Integer(r4), new Long(s1c.a().c));
                                    this.b = true;
                                    if (alaVar.c(niaVar, this) != m03Var) {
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
                ala alaVar2 = wi9Var.e;
                int intValue = num3 == 0 ? num3.intValue() : wi9.g;
                wi9Var.a.getClass();
                nia niaVar2 = new nia(bool, d, num, new Integer(intValue), new Long(s1c.a().c));
                this.b = true;
                return alaVar2.c(niaVar2, this) != m03Var ? m03Var : obj2;
            default:
                boolean z9 = this.b;
                if (!z9) {
                    q8f.b(obj);
                    Object obj7 = this.c;
                    this.b = true;
                    return ((iq4) obj3).c(obj7, this) == m03Var ? m03Var : obj2;
                }
                if (z9) {
                    q8f.b(obj);
                    return obj2;
                }
                irb.b("call to 'resume' before 'invoke' with coroutine");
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
