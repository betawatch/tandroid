// default package

import android.util.Log;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class gj1 extends ajb implements vu4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gj1(Object obj, Object obj2, hx2 hx2Var, byte b) {
        super(2, hx2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // ih0
    public final hx2 create(Object obj, hx2 hx2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                gj1 gj1Var = new gj1((hj1) obj2, hx2Var, (byte) 0);
                gj1Var.c = obj;
                return gj1Var;
            case 1:
                gj1 gj1Var2 = new gj1((hj1) obj2, hx2Var, (byte) 1);
                gj1Var2.c = obj;
                return gj1Var2;
            case 2:
                gj1 gj1Var3 = new gj1((j8a) obj2, hx2Var, (byte) 2);
                gj1Var3.c = obj;
                return gj1Var3;
            case 3:
                gj1 gj1Var4 = new gj1((List) obj2, hx2Var, (byte) 3);
                gj1Var4.c = obj;
                return gj1Var4;
            case 4:
                return new gj1((vu4) this.c, (w63) obj2, hx2Var, (byte) 4);
            case 5:
                gj1 gj1Var5 = new gj1((a93) obj2, hx2Var, (byte) 5);
                gj1Var5.c = obj;
                return gj1Var5;
            case 6:
                return new gj1((ty5) this.c, (hu4) obj2, hx2Var, (byte) 6);
            case 7:
                gj1 gj1Var6 = new gj1((ne9) obj2, hx2Var, (byte) 7);
                gj1Var6.c = obj;
                return gj1Var6;
            default:
                gj1 gj1Var7 = new gj1((uo4) obj2, hx2Var, (byte) 8);
                gj1Var7.c = obj;
                return gj1Var7;
        }
    }

    @Override // vu4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fgf fgfVar = fgf.a;
        switch (b) {
            case 0:
                return ((gj1) create((vt8) obj, (hx2) obj2)).invokeSuspend(fgfVar);
            case 1:
                return ((gj1) create((uo4) obj, (hx2) obj2)).invokeSuspend(fgfVar);
            case 2:
                return ((gj1) create((cy2) obj, (hx2) obj2)).invokeSuspend(fgfVar);
            case 3:
                return ((gj1) create((d83) obj, (hx2) obj2)).invokeSuspend(fgfVar);
            case 4:
                return ((gj1) create((cy2) obj, (hx2) obj2)).invokeSuspend(fgfVar);
            case 5:
                return ((gj1) create((u67) obj, (hx2) obj2)).invokeSuspend(fgfVar);
            case 6:
                return ((gj1) create((cy2) obj, (hx2) obj2)).invokeSuspend(fgfVar);
            case 7:
                return ((gj1) create((JSONObject) obj, (hx2) obj2)).invokeSuspend(fgfVar);
            default:
                return ((gj1) create(obj, (hx2) obj2)).invokeSuspend(fgfVar);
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
    /* JADX WARN: Type inference failed for: r7v0, types: [hx2] */
    /* JADX WARN: Type inference failed for: r7v7 */
    @Override // ih0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object invoke;
        Object oi9Var;
        Object a;
        Boolean bool;
        Double d;
        Integer num;
        Integer num2;
        Double d2;
        Boolean bool2;
        byte b = this.a;
        Object obj2 = fgf.a;
        Object obj3 = this.d;
        byte b2 = 1;
        dy2 dy2Var = dy2.a;
        Integer num3 = 0;
        r7 = null;
        Integer num4 = null;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        x7i.b(obj);
                        return obj2;
                    }
                    une.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x7i.b(obj);
                vt8 vt8Var = (vt8) this.c;
                hj1 hj1Var = (hj1) obj3;
                this.b = true;
                switch (hj1Var.d) {
                    case 0:
                        invoke = ((m83) hj1Var.e).invoke(vt8Var, this);
                        break;
                    default:
                        invoke = ((to4) hj1Var.e).o(new tba(vt8Var), this);
                        if (invoke != dy2Var) {
                            invoke = obj2;
                            break;
                        }
                        break;
                }
                return invoke == dy2Var ? dy2Var : obj2;
            case 1:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        x7i.b(obj);
                        return obj2;
                    }
                    une.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x7i.b(obj);
                uo4 uo4Var = (uo4) this.c;
                this.b = true;
                Object o = ((to4) ((hj1) obj3).e).o(uo4Var, this);
                if (o != dy2Var) {
                    o = obj2;
                }
                return o == dy2Var ? dy2Var : obj2;
            case 2:
                boolean z3 = this.b;
                try {
                    if (!z3) {
                        x7i.b(obj);
                        j8a j8aVar = (j8a) obj3;
                        this.b = true;
                        if (j8aVar.a(this, obj2) == dy2Var) {
                            return dy2Var;
                        }
                    } else {
                        if (!z3) {
                            une.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x7i.b(obj);
                    }
                    oi9Var = obj2;
                } catch (Throwable th) {
                    oi9Var = new oi9(th);
                }
                if (oi9Var instanceof oi9) {
                    obj2 = new kk1(pi9.a(oi9Var));
                }
                return new mk1(obj2);
            case 3:
                boolean z4 = this.b;
                if (!z4) {
                    x7i.b(obj);
                    d83 d83Var = (d83) this.c;
                    this.b = true;
                    return ap6.c.i((List) obj3, d83Var, this) == dy2Var ? dy2Var : obj2;
                }
                if (z4) {
                    x7i.b(obj);
                    return obj2;
                }
                une.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                boolean z5 = this.b;
                if (z5) {
                    if (z5) {
                        x7i.b(obj);
                        return obj;
                    }
                    une.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x7i.b(obj);
                vu4 vu4Var = (vu4) this.c;
                Object obj4 = ((w63) obj3).b;
                this.b = true;
                Object invoke2 = vu4Var.invoke(obj4, this);
                return invoke2 == dy2Var ? dy2Var : invoke2;
            case 5:
                boolean z6 = this.b;
                if (!z6) {
                    x7i.b(obj);
                    u67 u67Var = (u67) this.c;
                    this.b = true;
                    return ((a93) obj3).d(u67Var, this) == dy2Var ? dy2Var : obj2;
                }
                if (z6) {
                    x7i.b(obj);
                    return obj2;
                }
                une.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                ty5 ty5Var = (ty5) this.c;
                ThreadLocal threadLocal = ty5Var.b;
                boolean z7 = this.b;
                try {
                    if (z7) {
                        if (!z7) {
                            une.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x7i.b(obj);
                        a = obj;
                        return (in7) a;
                    }
                    x7i.b(obj);
                    Object obj5 = threadLocal.get();
                    Boolean bool3 = Boolean.TRUE;
                    if (lv5.a(obj5, bool3)) {
                        une.b("Don't call JavaDataStorage.edit() from within an existing edit() callback.\nThis causes deadlocks, and is generally indicative of a code smell.\nInstead, either pass around the initial `MutablePreferences` instance, or don't do everything in a single callback. ");
                        return null;
                    }
                    threadLocal.set(bool3);
                    fp8 fp8Var = ty5Var.c;
                    i83 i83Var = new i83((hu4) obj3, num3, (byte) 2);
                    this.b = true;
                    a = fp8Var.a(new ep8(i83Var, num3, b2), this);
                    if (a == dy2Var) {
                        return dy2Var;
                    }
                    return (in7) a;
                } finally {
                    threadLocal.set(Boolean.FALSE);
                }
                threadLocal.set(Boolean.FALSE);
            case 7:
                ne9 ne9Var = (ne9) obj3;
                boolean z8 = this.b;
                if (z8) {
                    if (z8) {
                        x7i.b(obj);
                        return obj2;
                    }
                    une.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x7i.b(obj);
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
                                    i4h.a(Log.e("FirebaseSessions", "Error parsing the configs remotely fetched: ", e));
                                    num = num2;
                                    d = d2;
                                    bool = bool2;
                                    num3 = num4;
                                    nfa nfaVar = ne9Var.e;
                                    if (num3 == 0) {
                                    }
                                    ne9Var.a.getClass();
                                    dda ddaVar = new dda(bool, d, num, new Integer(r4), new Long(qye.a().c));
                                    this.b = true;
                                    if (nfaVar.c(ddaVar, this) != dy2Var) {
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
                nfa nfaVar2 = ne9Var.e;
                int intValue = num3 == 0 ? num3.intValue() : ne9.g;
                ne9Var.a.getClass();
                dda ddaVar2 = new dda(bool, d, num, new Integer(intValue), new Long(qye.a().c));
                this.b = true;
                return nfaVar2.c(ddaVar2, this) != dy2Var ? dy2Var : obj2;
            default:
                boolean z9 = this.b;
                if (!z9) {
                    x7i.b(obj);
                    Object obj7 = this.c;
                    this.b = true;
                    return ((uo4) obj3).c(obj7, this) == dy2Var ? dy2Var : obj2;
                }
                if (z9) {
                    x7i.b(obj);
                    return obj2;
                }
                une.b("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gj1(Object obj, hx2 hx2Var, byte b) {
        super(2, hx2Var);
        this.a = b;
        this.d = obj;
    }
}
