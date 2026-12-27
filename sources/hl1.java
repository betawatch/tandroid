// default package

import android.util.Log;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class hl1 extends b0c implements k15 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hl1(Object obj, Object obj2, p13 p13Var, byte b) {
        super(2, p13Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // hi0
    public final p13 create(Object obj, p13 p13Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                hl1 hl1Var = new hl1((il1) obj2, p13Var, (byte) 0);
                hl1Var.c = obj;
                return hl1Var;
            case 1:
                hl1 hl1Var2 = new hl1((il1) obj2, p13Var, (byte) 1);
                hl1Var2.c = obj;
                return hl1Var2;
            case 2:
                hl1 hl1Var3 = new hl1((tma) obj2, p13Var, (byte) 2);
                hl1Var3.c = obj;
                return hl1Var3;
            case 3:
                hl1 hl1Var4 = new hl1((List) obj2, p13Var, (byte) 3);
                hl1Var4.c = obj;
                return hl1Var4;
            case 4:
                return new hl1((k15) this.c, (hb3) obj2, p13Var, (byte) 4);
            case 5:
                hl1 hl1Var5 = new hl1((ld3) obj2, p13Var, (byte) 5);
                hl1Var5.c = obj;
                return hl1Var5;
            case 6:
                return new hl1((v76) this.c, (w05) obj2, p13Var, (byte) 6);
            case 7:
                hl1 hl1Var6 = new hl1((kr9) obj2, p13Var, (byte) 7);
                hl1Var6.c = obj;
                return hl1Var6;
            default:
                hl1 hl1Var7 = new hl1((dv4) obj2, p13Var, (byte) 8);
                hl1Var7.c = obj;
                return hl1Var7;
        }
    }

    @Override // k15
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        rde rdeVar = rde.a;
        switch (b) {
            case 0:
                return ((hl1) create((s59) obj, (p13) obj2)).invokeSuspend(rdeVar);
            case 1:
                return ((hl1) create((dv4) obj, (p13) obj2)).invokeSuspend(rdeVar);
            case 2:
                return ((hl1) create((k23) obj, (p13) obj2)).invokeSuspend(rdeVar);
            case 3:
                return ((hl1) create((oc3) obj, (p13) obj2)).invokeSuspend(rdeVar);
            case 4:
                return ((hl1) create((k23) obj, (p13) obj2)).invokeSuspend(rdeVar);
            case 5:
                return ((hl1) create((mg7) obj, (p13) obj2)).invokeSuspend(rdeVar);
            case 6:
                return ((hl1) create((k23) obj, (p13) obj2)).invokeSuspend(rdeVar);
            case 7:
                return ((hl1) create((JSONObject) obj, (p13) obj2)).invokeSuspend(rdeVar);
            default:
                return ((hl1) create(obj, (p13) obj2)).invokeSuspend(rdeVar);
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
    /* JADX WARN: Type inference failed for: r7v0, types: [p13] */
    /* JADX WARN: Type inference failed for: r7v7 */
    @Override // hi0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object invoke;
        Object ov9Var;
        Object a;
        Boolean bool;
        Double d;
        Integer num;
        Integer num2;
        Double d2;
        Boolean bool2;
        byte b = this.a;
        Object obj2 = rde.a;
        Object obj3 = this.d;
        byte b2 = 1;
        l23 l23Var = l23.a;
        Integer num3 = 0;
        r7 = null;
        Integer num4 = null;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        q5h.b(obj);
                        return obj2;
                    }
                    dld.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                q5h.b(obj);
                s59 s59Var = (s59) this.c;
                il1 il1Var = (il1) obj3;
                this.b = true;
                switch (il1Var.d) {
                    case 0:
                        invoke = ((xc3) il1Var.e).invoke(s59Var, this);
                        break;
                    default:
                        invoke = ((cv4) il1Var.e).f(new jqa(s59Var), this);
                        if (invoke != l23Var) {
                            invoke = obj2;
                            break;
                        }
                        break;
                }
                return invoke == l23Var ? l23Var : obj2;
            case 1:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        q5h.b(obj);
                        return obj2;
                    }
                    dld.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                q5h.b(obj);
                dv4 dv4Var = (dv4) this.c;
                this.b = true;
                Object f = ((cv4) ((il1) obj3).e).f(dv4Var, this);
                if (f != l23Var) {
                    f = obj2;
                }
                return f == l23Var ? l23Var : obj2;
            case 2:
                boolean z3 = this.b;
                try {
                    if (!z3) {
                        q5h.b(obj);
                        tma tmaVar = (tma) obj3;
                        this.b = true;
                        if (tmaVar.a(this, obj2) == l23Var) {
                            return l23Var;
                        }
                    } else {
                        if (!z3) {
                            dld.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        q5h.b(obj);
                    }
                    ov9Var = obj2;
                } catch (Throwable th) {
                    ov9Var = new ov9(th);
                }
                if (ov9Var instanceof ov9) {
                    obj2 = new nm1(pv9.a(ov9Var));
                }
                return new pm1(obj2);
            case 3:
                boolean z4 = this.b;
                if (!z4) {
                    q5h.b(obj);
                    oc3 oc3Var = (oc3) this.c;
                    this.b = true;
                    return my6.c.m((List) obj3, oc3Var, this) == l23Var ? l23Var : obj2;
                }
                if (z4) {
                    q5h.b(obj);
                    return obj2;
                }
                dld.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                boolean z5 = this.b;
                if (z5) {
                    if (z5) {
                        q5h.b(obj);
                        return obj;
                    }
                    dld.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                q5h.b(obj);
                k15 k15Var = (k15) this.c;
                Object obj4 = ((hb3) obj3).b;
                this.b = true;
                Object invoke2 = k15Var.invoke(obj4, this);
                return invoke2 == l23Var ? l23Var : invoke2;
            case 5:
                boolean z6 = this.b;
                if (!z6) {
                    q5h.b(obj);
                    mg7 mg7Var = (mg7) this.c;
                    this.b = true;
                    return ((ld3) obj3).d(mg7Var, this) == l23Var ? l23Var : obj2;
                }
                if (z6) {
                    q5h.b(obj);
                    return obj2;
                }
                dld.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                v76 v76Var = (v76) this.c;
                ThreadLocal threadLocal = v76Var.b;
                boolean z7 = this.b;
                try {
                    if (z7) {
                        if (!z7) {
                            dld.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        q5h.b(obj);
                        a = obj;
                        return (mx7) a;
                    }
                    q5h.b(obj);
                    Object obj5 = threadLocal.get();
                    Boolean bool3 = Boolean.TRUE;
                    if (i46.a(obj5, bool3)) {
                        dld.b("Don't call JavaDataStorage.edit() from within an existing edit() callback.\nThis causes deadlocks, and is generally indicative of a code smell.\nInstead, either pass around the initial `MutablePreferences` instance, or don't do everything in a single callback. ");
                        return null;
                    }
                    threadLocal.set(bool3);
                    v09 v09Var = v76Var.c;
                    tc3 tc3Var = new tc3((w05) obj3, num3, (byte) 2);
                    this.b = true;
                    a = v09Var.a(new u09(tc3Var, num3, b2), this);
                    if (a == l23Var) {
                        return l23Var;
                    }
                    return (mx7) a;
                } finally {
                    threadLocal.set(Boolean.FALSE);
                }
                threadLocal.set(Boolean.FALSE);
            case 7:
                kr9 kr9Var = (kr9) obj3;
                boolean z8 = this.b;
                if (z8) {
                    if (z8) {
                        q5h.b(obj);
                        return obj2;
                    }
                    dld.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                q5h.b(obj);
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
                                    y1g.a(Log.e("FirebaseSessions", "Error parsing the configs remotely fetched: ", e));
                                    num = num2;
                                    d = d2;
                                    bool = bool2;
                                    num3 = num4;
                                    nua nuaVar = kr9Var.e;
                                    if (num3 == 0) {
                                    }
                                    kr9Var.a.getClass();
                                    zra zraVar = new zra(bool, d, num, new Integer(r4), new Long(rvd.a().c));
                                    this.b = true;
                                    if (nuaVar.c(zraVar, this) != l23Var) {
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
                nua nuaVar2 = kr9Var.e;
                int intValue = num3 == 0 ? num3.intValue() : kr9.g;
                kr9Var.a.getClass();
                zra zraVar2 = new zra(bool, d, num, new Integer(intValue), new Long(rvd.a().c));
                this.b = true;
                return nuaVar2.c(zraVar2, this) != l23Var ? l23Var : obj2;
            default:
                boolean z9 = this.b;
                if (!z9) {
                    q5h.b(obj);
                    Object obj7 = this.c;
                    this.b = true;
                    return ((dv4) obj3).c(obj7, this) == l23Var ? l23Var : obj2;
                }
                if (z9) {
                    q5h.b(obj);
                    return obj2;
                }
                dld.b("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hl1(Object obj, p13 p13Var, byte b) {
        super(2, p13Var);
        this.a = b;
        this.d = obj;
    }
}
