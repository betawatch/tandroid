// default package

import android.util.Log;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class jj1 extends hnb implements jv4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jj1(Object obj, Object obj2, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // og0
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                jj1 jj1Var = new jj1((kj1) obj2, wy2Var, (byte) 0);
                jj1Var.c = obj;
                return jj1Var;
            case 1:
                jj1 jj1Var2 = new jj1((kj1) obj2, wy2Var, (byte) 1);
                jj1Var2.c = obj;
                return jj1Var2;
            case 2:
                jj1 jj1Var3 = new jj1((hba) obj2, wy2Var, (byte) 2);
                jj1Var3.c = obj;
                return jj1Var3;
            case 3:
                jj1 jj1Var4 = new jj1((List) obj2, wy2Var, (byte) 3);
                jj1Var4.c = obj;
                return jj1Var4;
            case 4:
                return new jj1((jv4) this.c, (j83) obj2, wy2Var, (byte) 4);
            case 5:
                jj1 jj1Var5 = new jj1((na3) obj2, wy2Var, (byte) 5);
                jj1Var5.c = obj;
                return jj1Var5;
            case 6:
                return new jj1((iz5) this.c, (vu4) obj2, wy2Var, (byte) 6);
            case 7:
                jj1 jj1Var6 = new jj1((pg9) obj2, wy2Var, (byte) 7);
                jj1Var6.c = obj;
                return jj1Var6;
            default:
                jj1 jj1Var7 = new jj1((pp4) obj2, wy2Var, (byte) 8);
                jj1Var7.c = obj;
                return jj1Var7;
        }
    }

    @Override // jv4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        vgc vgcVar = vgc.a;
        switch (b) {
            case 0:
                return ((jj1) create((jv8) obj, (wy2) obj2)).invokeSuspend(vgcVar);
            case 1:
                return ((jj1) create((pp4) obj, (wy2) obj2)).invokeSuspend(vgcVar);
            case 2:
                return ((jj1) create((rz2) obj, (wy2) obj2)).invokeSuspend(vgcVar);
            case 3:
                return ((jj1) create((q93) obj, (wy2) obj2)).invokeSuspend(vgcVar);
            case 4:
                return ((jj1) create((rz2) obj, (wy2) obj2)).invokeSuspend(vgcVar);
            case 5:
                return ((jj1) create((t77) obj, (wy2) obj2)).invokeSuspend(vgcVar);
            case 6:
                return ((jj1) create((rz2) obj, (wy2) obj2)).invokeSuspend(vgcVar);
            case 7:
                return ((jj1) create((JSONObject) obj, (wy2) obj2)).invokeSuspend(vgcVar);
            default:
                return ((jj1) create(obj, (wy2) obj2)).invokeSuspend(vgcVar);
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
    /* JADX WARN: Type inference failed for: r7v0, types: [wy2] */
    /* JADX WARN: Type inference failed for: r7v7 */
    @Override // og0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object invoke;
        Object xk9Var;
        Object a;
        Boolean bool;
        Double d;
        Integer num;
        Integer num2;
        Double d2;
        Boolean bool2;
        byte b = this.a;
        Object obj2 = vgc.a;
        Object obj3 = this.d;
        byte b2 = 1;
        sz2 sz2Var = sz2.a;
        Integer num3 = 0;
        r7 = null;
        Integer num4 = null;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        e6f.b(obj);
                        return obj2;
                    }
                    xob.c("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                e6f.b(obj);
                jv8 jv8Var = (jv8) this.c;
                kj1 kj1Var = (kj1) obj3;
                this.b = true;
                switch (kj1Var.d) {
                    case 0:
                        invoke = ((z93) kj1Var.e).invoke(jv8Var, this);
                        break;
                    default:
                        invoke = ((op4) kj1Var.e).k(new xea(jv8Var), this);
                        if (invoke != sz2Var) {
                            invoke = obj2;
                            break;
                        }
                        break;
                }
                return invoke == sz2Var ? sz2Var : obj2;
            case 1:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        e6f.b(obj);
                        return obj2;
                    }
                    xob.c("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                e6f.b(obj);
                pp4 pp4Var = (pp4) this.c;
                this.b = true;
                Object k = ((op4) ((kj1) obj3).e).k(pp4Var, this);
                if (k != sz2Var) {
                    k = obj2;
                }
                return k == sz2Var ? sz2Var : obj2;
            case 2:
                boolean z3 = this.b;
                try {
                    if (!z3) {
                        e6f.b(obj);
                        hba hbaVar = (hba) obj3;
                        this.b = true;
                        if (hbaVar.a(this, obj2) == sz2Var) {
                            return sz2Var;
                        }
                    } else {
                        if (!z3) {
                            xob.c("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        e6f.b(obj);
                    }
                    xk9Var = obj2;
                } catch (Throwable th) {
                    xk9Var = new xk9(th);
                }
                if (xk9Var instanceof xk9) {
                    obj2 = new ok1(yk9.a(xk9Var));
                }
                return new qk1(obj2);
            case 3:
                boolean z4 = this.b;
                if (!z4) {
                    e6f.b(obj);
                    q93 q93Var = (q93) this.c;
                    this.b = true;
                    return ep6.c.Q((List) obj3, q93Var, this) == sz2Var ? sz2Var : obj2;
                }
                if (z4) {
                    e6f.b(obj);
                    return obj2;
                }
                xob.c("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                boolean z5 = this.b;
                if (z5) {
                    if (z5) {
                        e6f.b(obj);
                        return obj;
                    }
                    xob.c("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                e6f.b(obj);
                jv4 jv4Var = (jv4) this.c;
                Object obj4 = ((j83) obj3).b;
                this.b = true;
                Object invoke2 = jv4Var.invoke(obj4, this);
                return invoke2 == sz2Var ? sz2Var : invoke2;
            case 5:
                boolean z6 = this.b;
                if (!z6) {
                    e6f.b(obj);
                    t77 t77Var = (t77) this.c;
                    this.b = true;
                    return ((na3) obj3).d(t77Var, this) == sz2Var ? sz2Var : obj2;
                }
                if (z6) {
                    e6f.b(obj);
                    return obj2;
                }
                xob.c("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                iz5 iz5Var = (iz5) this.c;
                ThreadLocal threadLocal = iz5Var.b;
                boolean z7 = this.b;
                try {
                    if (z7) {
                        if (!z7) {
                            xob.c("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        e6f.b(obj);
                        a = obj;
                        return (eo7) a;
                    }
                    e6f.b(obj);
                    Object obj5 = threadLocal.get();
                    Boolean bool3 = Boolean.TRUE;
                    if (yv5.a(obj5, bool3)) {
                        xob.c("Don't call JavaDataStorage.edit() from within an existing edit() callback.\nThis causes deadlocks, and is generally indicative of a code smell.\nInstead, either pass around the initial `MutablePreferences` instance, or don't do everything in a single callback. ");
                        return null;
                    }
                    threadLocal.set(bool3);
                    mq8 mq8Var = iz5Var.c;
                    v93 v93Var = new v93((vu4) obj3, num3, (byte) 2);
                    this.b = true;
                    a = mq8Var.a(new lq8(v93Var, num3, b2), this);
                    if (a == sz2Var) {
                        return sz2Var;
                    }
                    return (eo7) a;
                } finally {
                    threadLocal.set(Boolean.FALSE);
                }
                threadLocal.set(Boolean.FALSE);
            case 7:
                pg9 pg9Var = (pg9) obj3;
                boolean z8 = this.b;
                if (z8) {
                    if (z8) {
                        e6f.b(obj);
                        return obj2;
                    }
                    xob.c("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                e6f.b(obj);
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
                                    g2e.a(Log.e("FirebaseSessions", "Error parsing the configs remotely fetched: ", e));
                                    num = num2;
                                    d = d2;
                                    bool = bool2;
                                    num3 = num4;
                                    ria riaVar = pg9Var.e;
                                    if (num3 == 0) {
                                    }
                                    pg9Var.a.getClass();
                                    fga fgaVar = new fga(bool, d, num, new Integer(r4), new Long(fzb.a().c));
                                    this.b = true;
                                    if (riaVar.c(fgaVar, this) != sz2Var) {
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
                ria riaVar2 = pg9Var.e;
                int intValue = num3 == 0 ? num3.intValue() : pg9.g;
                pg9Var.a.getClass();
                fga fgaVar2 = new fga(bool, d, num, new Integer(intValue), new Long(fzb.a().c));
                this.b = true;
                return riaVar2.c(fgaVar2, this) != sz2Var ? sz2Var : obj2;
            default:
                boolean z9 = this.b;
                if (!z9) {
                    e6f.b(obj);
                    Object obj7 = this.c;
                    this.b = true;
                    return ((pp4) obj3).c(obj7, this) == sz2Var ? sz2Var : obj2;
                }
                if (z9) {
                    e6f.b(obj);
                    return obj2;
                }
                xob.c("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jj1(Object obj, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.d = obj;
    }
}
