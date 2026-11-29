// default package

import android.util.Log;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ij1 extends yib implements kt4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ij1(Object obj, Object obj2, fy2 fy2Var, byte b) {
        super(2, fy2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // qg0
    public final fy2 create(Object obj, fy2 fy2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ij1 ij1Var = new ij1((jj1) obj2, fy2Var, (byte) 0);
                ij1Var.c = obj;
                return ij1Var;
            case 1:
                ij1 ij1Var2 = new ij1((jj1) obj2, fy2Var, (byte) 1);
                ij1Var2.c = obj;
                return ij1Var2;
            case 2:
                ij1 ij1Var3 = new ij1((g7a) obj2, fy2Var, (byte) 2);
                ij1Var3.c = obj;
                return ij1Var3;
            case 3:
                ij1 ij1Var4 = new ij1((List) obj2, fy2Var, (byte) 3);
                ij1Var4.c = obj;
                return ij1Var4;
            case 4:
                return new ij1((kt4) this.c, (s73) obj2, fy2Var, (byte) 4);
            case 5:
                ij1 ij1Var5 = new ij1((w93) obj2, fy2Var, (byte) 5);
                ij1Var5.c = obj;
                return ij1Var5;
            case 6:
                return new ij1((ww5) this.c, (ws4) obj2, fy2Var, (byte) 6);
            case 7:
                ij1 ij1Var6 = new ij1((sc9) obj2, fy2Var, (byte) 7);
                ij1Var6.c = obj;
                return ij1Var6;
            default:
                ij1 ij1Var7 = new ij1((qn4) obj2, fy2Var, (byte) 8);
                ij1Var7.c = obj;
                return ij1Var7;
        }
    }

    @Override // kt4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        icc iccVar = icc.a;
        switch (b) {
            case 0:
                return ((ij1) create((gr8) obj, (fy2) obj2)).invokeSuspend(iccVar);
            case 1:
                return ((ij1) create((qn4) obj, (fy2) obj2)).invokeSuspend(iccVar);
            case 2:
                return ((ij1) create((az2) obj, (fy2) obj2)).invokeSuspend(iccVar);
            case 3:
                return ((ij1) create((z83) obj, (fy2) obj2)).invokeSuspend(iccVar);
            case 4:
                return ((ij1) create((az2) obj, (fy2) obj2)).invokeSuspend(iccVar);
            case 5:
                return ((ij1) create((i57) obj, (fy2) obj2)).invokeSuspend(iccVar);
            case 6:
                return ((ij1) create((az2) obj, (fy2) obj2)).invokeSuspend(iccVar);
            case 7:
                return ((ij1) create((JSONObject) obj, (fy2) obj2)).invokeSuspend(iccVar);
            default:
                return ((ij1) create(obj, (fy2) obj2)).invokeSuspend(iccVar);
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
    /* JADX WARN: Type inference failed for: r7v0, types: [fy2] */
    /* JADX WARN: Type inference failed for: r7v7 */
    @Override // qg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object invoke;
        Object ah9Var;
        Object a;
        Boolean bool;
        Double d;
        Integer num;
        Integer num2;
        Double d2;
        Boolean bool2;
        byte b = this.a;
        Object obj2 = icc.a;
        Object obj3 = this.d;
        byte b2 = 1;
        bz2 bz2Var = bz2.a;
        Integer num3 = 0;
        r7 = null;
        Integer num4 = null;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        w0f.b(obj);
                        return obj2;
                    }
                    okb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                w0f.b(obj);
                gr8 gr8Var = (gr8) this.c;
                jj1 jj1Var = (jj1) obj3;
                this.b = true;
                switch (jj1Var.d) {
                    case 0:
                        invoke = ((i93) jj1Var.e).invoke(gr8Var, this);
                        break;
                    default:
                        invoke = ((pn4) jj1Var.e).j(new waa(gr8Var), this);
                        if (invoke != bz2Var) {
                            invoke = obj2;
                            break;
                        }
                        break;
                }
                return invoke == bz2Var ? bz2Var : obj2;
            case 1:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        w0f.b(obj);
                        return obj2;
                    }
                    okb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                w0f.b(obj);
                qn4 qn4Var = (qn4) this.c;
                this.b = true;
                Object j = ((pn4) ((jj1) obj3).e).j(qn4Var, this);
                if (j != bz2Var) {
                    j = obj2;
                }
                return j == bz2Var ? bz2Var : obj2;
            case 2:
                boolean z3 = this.b;
                try {
                    if (!z3) {
                        w0f.b(obj);
                        g7a g7aVar = (g7a) obj3;
                        this.b = true;
                        if (g7aVar.a(this, obj2) == bz2Var) {
                            return bz2Var;
                        }
                    } else {
                        if (!z3) {
                            okb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        w0f.b(obj);
                    }
                    ah9Var = obj2;
                } catch (Throwable th) {
                    ah9Var = new ah9(th);
                }
                if (ah9Var instanceof ah9) {
                    obj2 = new nk1(bh9.a(ah9Var));
                }
                return new pk1(obj2);
            case 3:
                boolean z4 = this.b;
                if (!z4) {
                    w0f.b(obj);
                    z83 z83Var = (z83) this.c;
                    this.b = true;
                    return tm6.c.O((List) obj3, z83Var, this) == bz2Var ? bz2Var : obj2;
                }
                if (z4) {
                    w0f.b(obj);
                    return obj2;
                }
                okb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                boolean z5 = this.b;
                if (z5) {
                    if (z5) {
                        w0f.b(obj);
                        return obj;
                    }
                    okb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                w0f.b(obj);
                kt4 kt4Var = (kt4) this.c;
                Object obj4 = ((s73) obj3).b;
                this.b = true;
                Object invoke2 = kt4Var.invoke(obj4, this);
                return invoke2 == bz2Var ? bz2Var : invoke2;
            case 5:
                boolean z6 = this.b;
                if (!z6) {
                    w0f.b(obj);
                    i57 i57Var = (i57) this.c;
                    this.b = true;
                    return ((w93) obj3).d(i57Var, this) == bz2Var ? bz2Var : obj2;
                }
                if (z6) {
                    w0f.b(obj);
                    return obj2;
                }
                okb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                ww5 ww5Var = (ww5) this.c;
                ThreadLocal threadLocal = ww5Var.b;
                boolean z7 = this.b;
                try {
                    if (z7) {
                        if (!z7) {
                            okb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        w0f.b(obj);
                        a = obj;
                        return (wl7) a;
                    }
                    w0f.b(obj);
                    Object obj5 = threadLocal.get();
                    Boolean bool3 = Boolean.TRUE;
                    if (pt5.a(obj5, bool3)) {
                        okb.g("Don't call JavaDataStorage.edit() from within an existing edit() callback.\nThis causes deadlocks, and is generally indicative of a code smell.\nInstead, either pass around the initial `MutablePreferences` instance, or don't do everything in a single callback. ");
                        return null;
                    }
                    threadLocal.set(bool3);
                    jm8 jm8Var = ww5Var.c;
                    e93 e93Var = new e93((ws4) obj3, num3, (byte) 2);
                    this.b = true;
                    a = jm8Var.a(new im8(e93Var, num3, b2), this);
                    if (a == bz2Var) {
                        return bz2Var;
                    }
                    return (wl7) a;
                } finally {
                    threadLocal.set(Boolean.FALSE);
                }
                threadLocal.set(Boolean.FALSE);
            case 7:
                sc9 sc9Var = (sc9) obj3;
                boolean z8 = this.b;
                if (z8) {
                    if (z8) {
                        w0f.b(obj);
                        return obj2;
                    }
                    okb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                w0f.b(obj);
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
                                    zwd.a(Log.e("FirebaseSessions", "Error parsing the configs remotely fetched: ", e));
                                    num = num2;
                                    d = d2;
                                    bool = bool2;
                                    num3 = num4;
                                    qea qeaVar = sc9Var.e;
                                    if (num3 == 0) {
                                    }
                                    sc9Var.a.getClass();
                                    eca ecaVar = new eca(bool, d, num, new Integer(r4), new Long(uub.a().c));
                                    this.b = true;
                                    if (qeaVar.c(ecaVar, this) != bz2Var) {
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
                qea qeaVar2 = sc9Var.e;
                int intValue = num3 == 0 ? num3.intValue() : sc9.g;
                sc9Var.a.getClass();
                eca ecaVar2 = new eca(bool, d, num, new Integer(intValue), new Long(uub.a().c));
                this.b = true;
                return qeaVar2.c(ecaVar2, this) != bz2Var ? bz2Var : obj2;
            default:
                boolean z9 = this.b;
                if (!z9) {
                    w0f.b(obj);
                    Object obj7 = this.c;
                    this.b = true;
                    return ((qn4) obj3).c(obj7, this) == bz2Var ? bz2Var : obj2;
                }
                if (z9) {
                    w0f.b(obj);
                    return obj2;
                }
                okb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ij1(Object obj, fy2 fy2Var, byte b) {
        super(2, fy2Var);
        this.a = b;
        this.d = obj;
    }
}
