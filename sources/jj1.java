// default package

import android.util.Log;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class jj1 extends ulb implements av4 {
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

    @Override // ng0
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
                jj1 jj1Var3 = new jj1((z9a) obj2, wy2Var, (byte) 2);
                jj1Var3.c = obj;
                return jj1Var3;
            case 3:
                jj1 jj1Var4 = new jj1((List) obj2, wy2Var, (byte) 3);
                jj1Var4.c = obj;
                return jj1Var4;
            case 4:
                return new jj1((av4) this.c, (j83) obj2, wy2Var, (byte) 4);
            case 5:
                jj1 jj1Var5 = new jj1((na3) obj2, wy2Var, (byte) 5);
                jj1Var5.c = obj;
                return jj1Var5;
            case 6:
                return new jj1((xy5) this.c, (mu4) obj2, wy2Var, (byte) 6);
            case 7:
                jj1 jj1Var6 = new jj1((kf9) obj2, wy2Var, (byte) 7);
                jj1Var6.c = obj;
                return jj1Var6;
            default:
                jj1 jj1Var7 = new jj1((gp4) obj2, wy2Var, (byte) 8);
                jj1Var7.c = obj;
                return jj1Var7;
        }
    }

    @Override // av4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        switch (b) {
            case 0:
                return ((jj1) create((bu8) obj, (wy2) obj2)).invokeSuspend(gfcVar);
            case 1:
                return ((jj1) create((gp4) obj, (wy2) obj2)).invokeSuspend(gfcVar);
            case 2:
                return ((jj1) create((rz2) obj, (wy2) obj2)).invokeSuspend(gfcVar);
            case 3:
                return ((jj1) create((q93) obj, (wy2) obj2)).invokeSuspend(gfcVar);
            case 4:
                return ((jj1) create((rz2) obj, (wy2) obj2)).invokeSuspend(gfcVar);
            case 5:
                return ((jj1) create((i77) obj, (wy2) obj2)).invokeSuspend(gfcVar);
            case 6:
                return ((jj1) create((rz2) obj, (wy2) obj2)).invokeSuspend(gfcVar);
            case 7:
                return ((jj1) create((JSONObject) obj, (wy2) obj2)).invokeSuspend(gfcVar);
            default:
                return ((jj1) create(obj, (wy2) obj2)).invokeSuspend(gfcVar);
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
    @Override // ng0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object invoke;
        Object rj9Var;
        Object a;
        Boolean bool;
        Double d;
        Integer num;
        Integer num2;
        Double d2;
        Boolean bool2;
        byte b = this.a;
        Object obj2 = gfc.a;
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
                        k4f.b(obj);
                        return obj2;
                    }
                    knb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                k4f.b(obj);
                bu8 bu8Var = (bu8) this.c;
                kj1 kj1Var = (kj1) obj3;
                this.b = true;
                switch (kj1Var.d) {
                    case 0:
                        invoke = ((z93) kj1Var.e).invoke(bu8Var, this);
                        break;
                    default:
                        invoke = ((fp4) kj1Var.e).k(new qda(bu8Var), this);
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
                        k4f.b(obj);
                        return obj2;
                    }
                    knb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                k4f.b(obj);
                gp4 gp4Var = (gp4) this.c;
                this.b = true;
                Object k = ((fp4) ((kj1) obj3).e).k(gp4Var, this);
                if (k != sz2Var) {
                    k = obj2;
                }
                return k == sz2Var ? sz2Var : obj2;
            case 2:
                boolean z3 = this.b;
                try {
                    if (!z3) {
                        k4f.b(obj);
                        z9a z9aVar = (z9a) obj3;
                        this.b = true;
                        if (z9aVar.a(this, obj2) == sz2Var) {
                            return sz2Var;
                        }
                    } else {
                        if (!z3) {
                            knb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        k4f.b(obj);
                    }
                    rj9Var = obj2;
                } catch (Throwable th) {
                    rj9Var = new rj9(th);
                }
                if (rj9Var instanceof rj9) {
                    obj2 = new ok1(sj9.a(rj9Var));
                }
                return new qk1(obj2);
            case 3:
                boolean z4 = this.b;
                if (!z4) {
                    k4f.b(obj);
                    q93 q93Var = (q93) this.c;
                    this.b = true;
                    return to6.c.P((List) obj3, q93Var, this) == sz2Var ? sz2Var : obj2;
                }
                if (z4) {
                    k4f.b(obj);
                    return obj2;
                }
                knb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                boolean z5 = this.b;
                if (z5) {
                    if (z5) {
                        k4f.b(obj);
                        return obj;
                    }
                    knb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                k4f.b(obj);
                av4 av4Var = (av4) this.c;
                Object obj4 = ((j83) obj3).b;
                this.b = true;
                Object invoke2 = av4Var.invoke(obj4, this);
                return invoke2 == sz2Var ? sz2Var : invoke2;
            case 5:
                boolean z6 = this.b;
                if (!z6) {
                    k4f.b(obj);
                    i77 i77Var = (i77) this.c;
                    this.b = true;
                    return ((na3) obj3).d(i77Var, this) == sz2Var ? sz2Var : obj2;
                }
                if (z6) {
                    k4f.b(obj);
                    return obj2;
                }
                knb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                xy5 xy5Var = (xy5) this.c;
                ThreadLocal threadLocal = xy5Var.b;
                boolean z7 = this.b;
                try {
                    if (z7) {
                        if (!z7) {
                            knb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        k4f.b(obj);
                        a = obj;
                        return (tn7) a;
                    }
                    k4f.b(obj);
                    Object obj5 = threadLocal.get();
                    Boolean bool3 = Boolean.TRUE;
                    if (pv5.a(obj5, bool3)) {
                        knb.g("Don't call JavaDataStorage.edit() from within an existing edit() callback.\nThis causes deadlocks, and is generally indicative of a code smell.\nInstead, either pass around the initial `MutablePreferences` instance, or don't do everything in a single callback. ");
                        return null;
                    }
                    threadLocal.set(bool3);
                    dp8 dp8Var = xy5Var.c;
                    v93 v93Var = new v93((mu4) obj3, num3, (byte) 2);
                    this.b = true;
                    a = dp8Var.a(new cp8(v93Var, num3, b2), this);
                    if (a == sz2Var) {
                        return sz2Var;
                    }
                    return (tn7) a;
                } finally {
                    threadLocal.set(Boolean.FALSE);
                }
                threadLocal.set(Boolean.FALSE);
            case 7:
                kf9 kf9Var = (kf9) obj3;
                boolean z8 = this.b;
                if (z8) {
                    if (z8) {
                        k4f.b(obj);
                        return obj2;
                    }
                    knb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                k4f.b(obj);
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
                                    r0e.a(Log.e("FirebaseSessions", "Error parsing the configs remotely fetched: ", e));
                                    num = num2;
                                    d = d2;
                                    bool = bool2;
                                    num3 = num4;
                                    kha khaVar = kf9Var.e;
                                    if (num3 == 0) {
                                    }
                                    kf9Var.a.getClass();
                                    yea yeaVar = new yea(bool, d, num, new Integer(r4), new Long(pxb.a().c));
                                    this.b = true;
                                    if (khaVar.c(yeaVar, this) != sz2Var) {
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
                kha khaVar2 = kf9Var.e;
                int intValue = num3 == 0 ? num3.intValue() : kf9.g;
                kf9Var.a.getClass();
                yea yeaVar2 = new yea(bool, d, num, new Integer(intValue), new Long(pxb.a().c));
                this.b = true;
                return khaVar2.c(yeaVar2, this) != sz2Var ? sz2Var : obj2;
            default:
                boolean z9 = this.b;
                if (!z9) {
                    k4f.b(obj);
                    Object obj7 = this.c;
                    this.b = true;
                    return ((gp4) obj3).c(obj7, this) == sz2Var ? sz2Var : obj2;
                }
                if (z9) {
                    k4f.b(obj);
                    return obj2;
                }
                knb.g("call to 'resume' before 'invoke' with coroutine");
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
