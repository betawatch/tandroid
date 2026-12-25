// default package

import android.util.Log;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ll1 extends bzb implements o15 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ll1(Object obj, Object obj2, v13 v13Var, byte b) {
        super(2, v13Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // ki0
    public final v13 create(Object obj, v13 v13Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ll1 ll1Var = new ll1((ml1) obj2, v13Var, (byte) 0);
                ll1Var.c = obj;
                return ll1Var;
            case 1:
                ll1 ll1Var2 = new ll1((ml1) obj2, v13Var, (byte) 1);
                ll1Var2.c = obj;
                return ll1Var2;
            case 2:
                ll1 ll1Var3 = new ll1((bma) obj2, v13Var, (byte) 2);
                ll1Var3.c = obj;
                return ll1Var3;
            case 3:
                ll1 ll1Var4 = new ll1((List) obj2, v13Var, (byte) 3);
                ll1Var4.c = obj;
                return ll1Var4;
            case 4:
                return new ll1((o15) this.c, (nb3) obj2, v13Var, (byte) 4);
            case 5:
                ll1 ll1Var5 = new ll1((rd3) obj2, v13Var, (byte) 5);
                ll1Var5.c = obj;
                return ll1Var5;
            case 6:
                return new ll1((a86) this.c, (a15) obj2, v13Var, (byte) 6);
            case 7:
                ll1 ll1Var6 = new ll1((qq9) obj2, v13Var, (byte) 7);
                ll1Var6.c = obj;
                return ll1Var6;
            default:
                ll1 ll1Var7 = new ll1((hv4) obj2, v13Var, (byte) 8);
                ll1Var7.c = obj;
                return ll1Var7;
        }
    }

    @Override // o15
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        etc etcVar = etc.a;
        switch (b) {
            case 0:
                return ((ll1) create((y49) obj, (v13) obj2)).invokeSuspend(etcVar);
            case 1:
                return ((ll1) create((hv4) obj, (v13) obj2)).invokeSuspend(etcVar);
            case 2:
                return ((ll1) create((q23) obj, (v13) obj2)).invokeSuspend(etcVar);
            case 3:
                return ((ll1) create((uc3) obj, (v13) obj2)).invokeSuspend(etcVar);
            case 4:
                return ((ll1) create((q23) obj, (v13) obj2)).invokeSuspend(etcVar);
            case 5:
                return ((ll1) create((gg7) obj, (v13) obj2)).invokeSuspend(etcVar);
            case 6:
                return ((ll1) create((q23) obj, (v13) obj2)).invokeSuspend(etcVar);
            case 7:
                return ((ll1) create((JSONObject) obj, (v13) obj2)).invokeSuspend(etcVar);
            default:
                return ((ll1) create(obj, (v13) obj2)).invokeSuspend(etcVar);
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
    /* JADX WARN: Type inference failed for: r7v0, types: [v13] */
    /* JADX WARN: Type inference failed for: r7v7 */
    @Override // ki0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object invoke;
        Object tu9Var;
        Object a;
        Boolean bool;
        Double d;
        Integer num;
        Integer num2;
        Double d2;
        Boolean bool2;
        byte b = this.a;
        Object obj2 = etc.a;
        Object obj3 = this.d;
        byte b2 = 1;
        r23 r23Var = r23.a;
        Integer num3 = 0;
        r7 = null;
        Integer num4 = null;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        blf.b(obj);
                        return obj2;
                    }
                    qac.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                blf.b(obj);
                y49 y49Var = (y49) this.c;
                ml1 ml1Var = (ml1) obj3;
                this.b = true;
                switch (ml1Var.d) {
                    case 0:
                        invoke = ((dd3) ml1Var.e).invoke(y49Var, this);
                        break;
                    default:
                        invoke = ((gv4) ml1Var.e).e(new rpa(y49Var), this);
                        if (invoke != r23Var) {
                            invoke = obj2;
                            break;
                        }
                        break;
                }
                return invoke == r23Var ? r23Var : obj2;
            case 1:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        blf.b(obj);
                        return obj2;
                    }
                    qac.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                blf.b(obj);
                hv4 hv4Var = (hv4) this.c;
                this.b = true;
                Object e = ((gv4) ((ml1) obj3).e).e(hv4Var, this);
                if (e != r23Var) {
                    e = obj2;
                }
                return e == r23Var ? r23Var : obj2;
            case 2:
                boolean z3 = this.b;
                try {
                    if (!z3) {
                        blf.b(obj);
                        bma bmaVar = (bma) obj3;
                        this.b = true;
                        if (bmaVar.a(this, obj2) == r23Var) {
                            return r23Var;
                        }
                    } else {
                        if (!z3) {
                            qac.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        blf.b(obj);
                    }
                    tu9Var = obj2;
                } catch (Throwable th) {
                    tu9Var = new tu9(th);
                }
                if (tu9Var instanceof tu9) {
                    obj2 = new rm1(uu9.a(tu9Var));
                }
                return new tm1(obj2);
            case 3:
                boolean z4 = this.b;
                if (!z4) {
                    blf.b(obj);
                    uc3 uc3Var = (uc3) this.c;
                    this.b = true;
                    return ey6.c.p((List) obj3, uc3Var, this) == r23Var ? r23Var : obj2;
                }
                if (z4) {
                    blf.b(obj);
                    return obj2;
                }
                qac.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                boolean z5 = this.b;
                if (z5) {
                    if (z5) {
                        blf.b(obj);
                        return obj;
                    }
                    qac.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                blf.b(obj);
                o15 o15Var = (o15) this.c;
                Object obj4 = ((nb3) obj3).b;
                this.b = true;
                Object invoke2 = o15Var.invoke(obj4, this);
                return invoke2 == r23Var ? r23Var : invoke2;
            case 5:
                boolean z6 = this.b;
                if (!z6) {
                    blf.b(obj);
                    gg7 gg7Var = (gg7) this.c;
                    this.b = true;
                    return ((rd3) obj3).d(gg7Var, this) == r23Var ? r23Var : obj2;
                }
                if (z6) {
                    blf.b(obj);
                    return obj2;
                }
                qac.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                a86 a86Var = (a86) this.c;
                ThreadLocal threadLocal = a86Var.b;
                boolean z7 = this.b;
                try {
                    if (z7) {
                        if (!z7) {
                            qac.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        blf.b(obj);
                        a = obj;
                        return (cx7) a;
                    }
                    blf.b(obj);
                    Object obj5 = threadLocal.get();
                    Boolean bool3 = Boolean.TRUE;
                    if (n46.a(obj5, bool3)) {
                        qac.g("Don't call JavaDataStorage.edit() from within an existing edit() callback.\nThis causes deadlocks, and is generally indicative of a code smell.\nInstead, either pass around the initial `MutablePreferences` instance, or don't do everything in a single callback. ");
                        return null;
                    }
                    threadLocal.set(bool3);
                    zz8 zz8Var = a86Var.c;
                    zc3 zc3Var = new zc3((a15) obj3, num3, (byte) 2);
                    this.b = true;
                    a = zz8Var.a(new yz8(zc3Var, num3, b2), this);
                    if (a == r23Var) {
                        return r23Var;
                    }
                    return (cx7) a;
                } finally {
                    threadLocal.set(Boolean.FALSE);
                }
                threadLocal.set(Boolean.FALSE);
            case 7:
                qq9 qq9Var = (qq9) obj3;
                boolean z8 = this.b;
                if (z8) {
                    if (z8) {
                        blf.b(obj);
                        return obj2;
                    }
                    qac.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                blf.b(obj);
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
                                    jhe.a(Log.e("FirebaseSessions", "Error parsing the configs remotely fetched: ", e));
                                    num = num2;
                                    d = d2;
                                    bool = bool2;
                                    num3 = num4;
                                    vta vtaVar = qq9Var.e;
                                    if (num3 == 0) {
                                    }
                                    qq9Var.a.getClass();
                                    hra hraVar = new hra(bool, d, num, new Integer(r4), new Long(cbc.a().c));
                                    this.b = true;
                                    if (vtaVar.c(hraVar, this) != r23Var) {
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
                vta vtaVar2 = qq9Var.e;
                int intValue = num3 == 0 ? num3.intValue() : qq9.g;
                qq9Var.a.getClass();
                hra hraVar2 = new hra(bool, d, num, new Integer(intValue), new Long(cbc.a().c));
                this.b = true;
                return vtaVar2.c(hraVar2, this) != r23Var ? r23Var : obj2;
            default:
                boolean z9 = this.b;
                if (!z9) {
                    blf.b(obj);
                    Object obj7 = this.c;
                    this.b = true;
                    return ((hv4) obj3).c(obj7, this) == r23Var ? r23Var : obj2;
                }
                if (z9) {
                    blf.b(obj);
                    return obj2;
                }
                qac.g("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ll1(Object obj, v13 v13Var, byte b) {
        super(2, v13Var);
        this.a = b;
        this.d = obj;
    }
}
