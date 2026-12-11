// default package

import android.util.Log;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class rj1 extends hob implements rv4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rj1(Object obj, Object obj2, dz2 dz2Var, byte b) {
        super(2, dz2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // yg0
    public final dz2 create(Object obj, dz2 dz2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                rj1 rj1Var = new rj1((sj1) obj2, dz2Var, (byte) 0);
                rj1Var.c = obj;
                return rj1Var;
            case 1:
                rj1 rj1Var2 = new rj1((sj1) obj2, dz2Var, (byte) 1);
                rj1Var2.c = obj;
                return rj1Var2;
            case 2:
                rj1 rj1Var3 = new rj1((fca) obj2, dz2Var, (byte) 2);
                rj1Var3.c = obj;
                return rj1Var3;
            case 3:
                rj1 rj1Var4 = new rj1((List) obj2, dz2Var, (byte) 3);
                rj1Var4.c = obj;
                return rj1Var4;
            case 4:
                return new rj1((rv4) this.c, (r83) obj2, dz2Var, (byte) 4);
            case 5:
                rj1 rj1Var5 = new rj1((va3) obj2, dz2Var, (byte) 5);
                rj1Var5.c = obj;
                return rj1Var5;
            case 6:
                return new rj1((p06) this.c, (dv4) obj2, dz2Var, (byte) 6);
            case 7:
                rj1 rj1Var6 = new rj1((uh9) obj2, dz2Var, (byte) 7);
                rj1Var6.c = obj;
                return rj1Var6;
            default:
                rj1 rj1Var7 = new rj1((vp4) obj2, dz2Var, (byte) 8);
                rj1Var7.c = obj;
                return rj1Var7;
        }
    }

    @Override // rv4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        mhc mhcVar = mhc.a;
        switch (b) {
            case 0:
                return ((rj1) create((kw8) obj, (dz2) obj2)).invokeSuspend(mhcVar);
            case 1:
                return ((rj1) create((vp4) obj, (dz2) obj2)).invokeSuspend(mhcVar);
            case 2:
                return ((rj1) create((yz2) obj, (dz2) obj2)).invokeSuspend(mhcVar);
            case 3:
                return ((rj1) create((y93) obj, (dz2) obj2)).invokeSuspend(mhcVar);
            case 4:
                return ((rj1) create((yz2) obj, (dz2) obj2)).invokeSuspend(mhcVar);
            case 5:
                return ((rj1) create((r87) obj, (dz2) obj2)).invokeSuspend(mhcVar);
            case 6:
                return ((rj1) create((yz2) obj, (dz2) obj2)).invokeSuspend(mhcVar);
            case 7:
                return ((rj1) create((JSONObject) obj, (dz2) obj2)).invokeSuspend(mhcVar);
            default:
                return ((rj1) create(obj, (dz2) obj2)).invokeSuspend(mhcVar);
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
    /* JADX WARN: Type inference failed for: r7v0, types: [dz2] */
    /* JADX WARN: Type inference failed for: r7v7 */
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object invoke;
        Object ul9Var;
        Object a;
        Boolean bool;
        Double d;
        Integer num;
        Integer num2;
        Double d2;
        Boolean bool2;
        byte b = this.a;
        Object obj2 = mhc.a;
        Object obj3 = this.d;
        byte b2 = 1;
        zz2 zz2Var = zz2.a;
        Integer num3 = 0;
        r7 = null;
        Integer num4 = null;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        w6f.b(obj);
                        return obj2;
                    }
                    xpb.d("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                w6f.b(obj);
                kw8 kw8Var = (kw8) this.c;
                sj1 sj1Var = (sj1) obj3;
                this.b = true;
                switch (sj1Var.d) {
                    case 0:
                        invoke = ((ha3) sj1Var.e).invoke(kw8Var, this);
                        break;
                    default:
                        invoke = ((up4) sj1Var.e).i(new vfa(kw8Var), this);
                        if (invoke != zz2Var) {
                            invoke = obj2;
                            break;
                        }
                        break;
                }
                return invoke == zz2Var ? zz2Var : obj2;
            case 1:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        w6f.b(obj);
                        return obj2;
                    }
                    xpb.d("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                w6f.b(obj);
                vp4 vp4Var = (vp4) this.c;
                this.b = true;
                Object i = ((up4) ((sj1) obj3).e).i(vp4Var, this);
                if (i != zz2Var) {
                    i = obj2;
                }
                return i == zz2Var ? zz2Var : obj2;
            case 2:
                boolean z3 = this.b;
                try {
                    if (!z3) {
                        w6f.b(obj);
                        fca fcaVar = (fca) obj3;
                        this.b = true;
                        if (fcaVar.a(this, obj2) == zz2Var) {
                            return zz2Var;
                        }
                    } else {
                        if (!z3) {
                            xpb.d("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        w6f.b(obj);
                    }
                    ul9Var = obj2;
                } catch (Throwable th) {
                    ul9Var = new ul9(th);
                }
                if (ul9Var instanceof ul9) {
                    obj2 = new wk1(vl9.a(ul9Var));
                }
                return new yk1(obj2);
            case 3:
                boolean z4 = this.b;
                if (!z4) {
                    w6f.b(obj);
                    y93 y93Var = (y93) this.c;
                    this.b = true;
                    return qq6.c.P((List) obj3, y93Var, this) == zz2Var ? zz2Var : obj2;
                }
                if (z4) {
                    w6f.b(obj);
                    return obj2;
                }
                xpb.d("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                boolean z5 = this.b;
                if (z5) {
                    if (z5) {
                        w6f.b(obj);
                        return obj;
                    }
                    xpb.d("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                w6f.b(obj);
                rv4 rv4Var = (rv4) this.c;
                Object obj4 = ((r83) obj3).b;
                this.b = true;
                Object invoke2 = rv4Var.invoke(obj4, this);
                return invoke2 == zz2Var ? zz2Var : invoke2;
            case 5:
                boolean z6 = this.b;
                if (!z6) {
                    w6f.b(obj);
                    r87 r87Var = (r87) this.c;
                    this.b = true;
                    return ((va3) obj3).d(r87Var, this) == zz2Var ? zz2Var : obj2;
                }
                if (z6) {
                    w6f.b(obj);
                    return obj2;
                }
                xpb.d("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                p06 p06Var = (p06) this.c;
                ThreadLocal threadLocal = p06Var.b;
                boolean z7 = this.b;
                try {
                    if (z7) {
                        if (!z7) {
                            xpb.d("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        w6f.b(obj);
                        a = obj;
                        return (ep7) a;
                    }
                    w6f.b(obj);
                    Object obj5 = threadLocal.get();
                    Boolean bool3 = Boolean.TRUE;
                    if (fx5.a(obj5, bool3)) {
                        xpb.d("Don't call JavaDataStorage.edit() from within an existing edit() callback.\nThis causes deadlocks, and is generally indicative of a code smell.\nInstead, either pass around the initial `MutablePreferences` instance, or don't do everything in a single callback. ");
                        return null;
                    }
                    threadLocal.set(bool3);
                    or8 or8Var = p06Var.c;
                    da3 da3Var = new da3((dv4) obj3, num3, (byte) 2);
                    this.b = true;
                    a = or8Var.a(new nr8(da3Var, num3, b2), this);
                    if (a == zz2Var) {
                        return zz2Var;
                    }
                    return (ep7) a;
                } finally {
                    threadLocal.set(Boolean.FALSE);
                }
                threadLocal.set(Boolean.FALSE);
            case 7:
                uh9 uh9Var = (uh9) obj3;
                boolean z8 = this.b;
                if (z8) {
                    if (z8) {
                        w6f.b(obj);
                        return obj2;
                    }
                    xpb.d("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                w6f.b(obj);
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
                                    x2e.a(Log.e("FirebaseSessions", "Error parsing the configs remotely fetched: ", e));
                                    num = num2;
                                    d = d2;
                                    bool = bool2;
                                    num3 = num4;
                                    qja qjaVar = uh9Var.e;
                                    if (num3 == 0) {
                                    }
                                    uh9Var.a.getClass();
                                    dha dhaVar = new dha(bool, d, num, new Integer(r4), new Long(b0c.a().c));
                                    this.b = true;
                                    if (qjaVar.c(dhaVar, this) != zz2Var) {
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
                qja qjaVar2 = uh9Var.e;
                int intValue = num3 == 0 ? num3.intValue() : uh9.g;
                uh9Var.a.getClass();
                dha dhaVar2 = new dha(bool, d, num, new Integer(intValue), new Long(b0c.a().c));
                this.b = true;
                return qjaVar2.c(dhaVar2, this) != zz2Var ? zz2Var : obj2;
            default:
                boolean z9 = this.b;
                if (!z9) {
                    w6f.b(obj);
                    Object obj7 = this.c;
                    this.b = true;
                    return ((vp4) obj3).c(obj7, this) == zz2Var ? zz2Var : obj2;
                }
                if (z9) {
                    w6f.b(obj);
                    return obj2;
                }
                xpb.d("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rj1(Object obj, dz2 dz2Var, byte b) {
        super(2, dz2Var);
        this.a = b;
        this.d = obj;
    }
}
