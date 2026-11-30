// default package

import android.util.Log;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ki1 extends vjb implements kt4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ki1(Object obj, Object obj2, kx2 kx2Var, byte b) {
        super(2, kx2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // qf0
    public final kx2 create(Object obj, kx2 kx2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ki1 ki1Var = new ki1((li1) obj2, kx2Var, (byte) 0);
                ki1Var.c = obj;
                return ki1Var;
            case 1:
                ki1 ki1Var2 = new ki1((li1) obj2, kx2Var, (byte) 1);
                ki1Var2.c = obj;
                return ki1Var2;
            case 2:
                ki1 ki1Var3 = new ki1((g8a) obj2, kx2Var, (byte) 2);
                ki1Var3.c = obj;
                return ki1Var3;
            case 3:
                ki1 ki1Var4 = new ki1((List) obj2, kx2Var, (byte) 3);
                ki1Var4.c = obj;
                return ki1Var4;
            case 4:
                return new ki1((kt4) this.c, (w63) obj2, kx2Var, (byte) 4);
            case 5:
                ki1 ki1Var5 = new ki1((a93) obj2, kx2Var, (byte) 5);
                ki1Var5.c = obj;
                return ki1Var5;
            case 6:
                return new ki1((ex5) this.c, (ws4) obj2, kx2Var, (byte) 6);
            case 7:
                ki1 ki1Var6 = new ki1((pd9) obj2, kx2Var, (byte) 7);
                ki1Var6.c = obj;
                return ki1Var6;
            default:
                ki1 ki1Var7 = new ki1((pn4) obj2, kx2Var, (byte) 8);
                ki1Var7.c = obj;
                return ki1Var7;
        }
    }

    @Override // kt4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        edc edcVar = edc.a;
        switch (b) {
            case 0:
                return ((ki1) create((hs8) obj, (kx2) obj2)).invokeSuspend(edcVar);
            case 1:
                return ((ki1) create((pn4) obj, (kx2) obj2)).invokeSuspend(edcVar);
            case 2:
                return ((ki1) create((fy2) obj, (kx2) obj2)).invokeSuspend(edcVar);
            case 3:
                return ((ki1) create((d83) obj, (kx2) obj2)).invokeSuspend(edcVar);
            case 4:
                return ((ki1) create((fy2) obj, (kx2) obj2)).invokeSuspend(edcVar);
            case 5:
                return ((ki1) create((q57) obj, (kx2) obj2)).invokeSuspend(edcVar);
            case 6:
                return ((ki1) create((fy2) obj, (kx2) obj2)).invokeSuspend(edcVar);
            case 7:
                return ((ki1) create((JSONObject) obj, (kx2) obj2)).invokeSuspend(edcVar);
            default:
                return ((ki1) create(obj, (kx2) obj2)).invokeSuspend(edcVar);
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
    /* JADX WARN: Type inference failed for: r7v0, types: [kx2] */
    /* JADX WARN: Type inference failed for: r7v7 */
    @Override // qf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object invoke;
        Object xh9Var;
        Object a;
        Boolean bool;
        Double d;
        Integer num;
        Integer num2;
        Double d2;
        Boolean bool2;
        byte b = this.a;
        Object obj2 = edc.a;
        Object obj3 = this.d;
        byte b2 = 1;
        gy2 gy2Var = gy2.a;
        Integer num3 = 0;
        r7 = null;
        Integer num4 = null;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        e2f.b(obj);
                        return obj2;
                    }
                    llb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                e2f.b(obj);
                hs8 hs8Var = (hs8) this.c;
                li1 li1Var = (li1) obj3;
                this.b = true;
                switch (li1Var.d) {
                    case 0:
                        invoke = ((m83) li1Var.e).invoke(hs8Var, this);
                        break;
                    default:
                        invoke = ((on4) li1Var.e).j(new wba(hs8Var), this);
                        if (invoke != gy2Var) {
                            invoke = obj2;
                            break;
                        }
                        break;
                }
                return invoke == gy2Var ? gy2Var : obj2;
            case 1:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        e2f.b(obj);
                        return obj2;
                    }
                    llb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                e2f.b(obj);
                pn4 pn4Var = (pn4) this.c;
                this.b = true;
                Object j = ((on4) ((li1) obj3).e).j(pn4Var, this);
                if (j != gy2Var) {
                    j = obj2;
                }
                return j == gy2Var ? gy2Var : obj2;
            case 2:
                boolean z3 = this.b;
                try {
                    if (!z3) {
                        e2f.b(obj);
                        g8a g8aVar = (g8a) obj3;
                        this.b = true;
                        if (g8aVar.a(this, obj2) == gy2Var) {
                            return gy2Var;
                        }
                    } else {
                        if (!z3) {
                            llb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        e2f.b(obj);
                    }
                    xh9Var = obj2;
                } catch (Throwable th) {
                    xh9Var = new xh9(th);
                }
                if (xh9Var instanceof xh9) {
                    obj2 = new pj1(yh9.a(xh9Var));
                }
                return new rj1(obj2);
            case 3:
                boolean z4 = this.b;
                if (!z4) {
                    e2f.b(obj);
                    d83 d83Var = (d83) this.c;
                    this.b = true;
                    return cn6.c.O((List) obj3, d83Var, this) == gy2Var ? gy2Var : obj2;
                }
                if (z4) {
                    e2f.b(obj);
                    return obj2;
                }
                llb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                boolean z5 = this.b;
                if (z5) {
                    if (z5) {
                        e2f.b(obj);
                        return obj;
                    }
                    llb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                e2f.b(obj);
                kt4 kt4Var = (kt4) this.c;
                Object obj4 = ((w63) obj3).b;
                this.b = true;
                Object invoke2 = kt4Var.invoke(obj4, this);
                return invoke2 == gy2Var ? gy2Var : invoke2;
            case 5:
                boolean z6 = this.b;
                if (!z6) {
                    e2f.b(obj);
                    q57 q57Var = (q57) this.c;
                    this.b = true;
                    return ((a93) obj3).d(q57Var, this) == gy2Var ? gy2Var : obj2;
                }
                if (z6) {
                    e2f.b(obj);
                    return obj2;
                }
                llb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                ex5 ex5Var = (ex5) this.c;
                ThreadLocal threadLocal = ex5Var.b;
                boolean z7 = this.b;
                try {
                    if (z7) {
                        if (!z7) {
                            llb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        e2f.b(obj);
                        a = obj;
                        return (dm7) a;
                    }
                    e2f.b(obj);
                    Object obj5 = threadLocal.get();
                    Boolean bool3 = Boolean.TRUE;
                    if (xt5.a(obj5, bool3)) {
                        llb.g("Don't call JavaDataStorage.edit() from within an existing edit() callback.\nThis causes deadlocks, and is generally indicative of a code smell.\nInstead, either pass around the initial `MutablePreferences` instance, or don't do everything in a single callback. ");
                        return null;
                    }
                    threadLocal.set(bool3);
                    in8 in8Var = ex5Var.c;
                    i83 i83Var = new i83((ws4) obj3, num3, (byte) 2);
                    this.b = true;
                    a = in8Var.a(new hn8(i83Var, num3, b2), this);
                    if (a == gy2Var) {
                        return gy2Var;
                    }
                    return (dm7) a;
                } finally {
                    threadLocal.set(Boolean.FALSE);
                }
                threadLocal.set(Boolean.FALSE);
            case 7:
                pd9 pd9Var = (pd9) obj3;
                boolean z8 = this.b;
                if (z8) {
                    if (z8) {
                        e2f.b(obj);
                        return obj2;
                    }
                    llb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                e2f.b(obj);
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
                                    jyd.a(Log.e("FirebaseSessions", "Error parsing the configs remotely fetched: ", e));
                                    num = num2;
                                    d = d2;
                                    bool = bool2;
                                    num3 = num4;
                                    qfa qfaVar = pd9Var.e;
                                    if (num3 == 0) {
                                    }
                                    pd9Var.a.getClass();
                                    eda edaVar = new eda(bool, d, num, new Integer(r4), new Long(pvb.a().c));
                                    this.b = true;
                                    if (qfaVar.c(edaVar, this) != gy2Var) {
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
                qfa qfaVar2 = pd9Var.e;
                int intValue = num3 == 0 ? num3.intValue() : pd9.g;
                pd9Var.a.getClass();
                eda edaVar2 = new eda(bool, d, num, new Integer(intValue), new Long(pvb.a().c));
                this.b = true;
                return qfaVar2.c(edaVar2, this) != gy2Var ? gy2Var : obj2;
            default:
                boolean z9 = this.b;
                if (!z9) {
                    e2f.b(obj);
                    Object obj7 = this.c;
                    this.b = true;
                    return ((pn4) obj3).c(obj7, this) == gy2Var ? gy2Var : obj2;
                }
                if (z9) {
                    e2f.b(obj);
                    return obj2;
                }
                llb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ki1(Object obj, kx2 kx2Var, byte b) {
        super(2, kx2Var);
        this.a = b;
        this.d = obj;
    }
}
