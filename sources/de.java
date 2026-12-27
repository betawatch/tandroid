// default package

import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class de extends Handler {
    public final /* synthetic */ byte a = 0;
    public WeakReference b;

    public de(kp9 kp9Var) {
        this.b = new WeakReference(kp9Var);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        n87 n87Var;
        switch (this.a) {
            case 0:
                int i = message.what;
                if (i != -3 && i != -2 && i != -1) {
                    if (i == 1) {
                        ((DialogInterface) message.obj).dismiss();
                        break;
                    }
                } else {
                    ((DialogInterface.OnClickListener) message.obj).onClick((DialogInterface) this.b.get(), message.what);
                    break;
                }
                break;
            default:
                kp9 kp9Var = (kp9) this.b.get();
                if (kp9Var != null) {
                    SparseArray sparseArray = kp9Var.n;
                    qp9 qp9Var = kp9Var.r;
                    ArrayList arrayList = qp9Var.w;
                    int i2 = message.what;
                    int i3 = message.arg1;
                    int i4 = message.arg2;
                    Object obj = message.obj;
                    Bundle peekData = message.peekData();
                    int i5 = 0;
                    lp9 lp9Var = null;
                    lp9 lp9Var2 = null;
                    switch (i2) {
                        case 0:
                            if (i3 == kp9Var.h) {
                                kp9Var.h = 0;
                                if (qp9Var.H == kp9Var) {
                                    qp9Var.q();
                                }
                            }
                            if (((np9) sparseArray.get(i3)) != null) {
                                sparseArray.remove(i3);
                                np9.a(null, null);
                                break;
                            }
                            break;
                        case 2:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle = (Bundle) obj;
                                if (kp9Var.f == 0 && i3 == kp9Var.h && i4 >= 1) {
                                    kp9Var.h = 0;
                                    kp9Var.f = i4;
                                    ww4 a = ww4.a(bundle);
                                    if (qp9Var.H == kp9Var) {
                                        qp9Var.g(a);
                                    }
                                    if (qp9Var.H == kp9Var) {
                                        qp9Var.I = true;
                                        int size = arrayList.size();
                                        while (i5 < size) {
                                            ((lp9) arrayList.get(i5)).b(qp9Var.H);
                                            i5++;
                                        }
                                        v77 v77Var = (v77) qp9Var.h;
                                        if (v77Var != null) {
                                            kp9 kp9Var2 = qp9Var.H;
                                            int i6 = kp9Var2.d;
                                            kp9Var2.d = i6 + 1;
                                            kp9Var2.b(10, i6, 0, v77Var.a, null);
                                            break;
                                        }
                                    }
                                }
                            }
                            break;
                        case 3:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle2 = (Bundle) obj;
                                np9 np9Var = (np9) sparseArray.get(i3);
                                if (np9Var != null) {
                                    sparseArray.remove(i3);
                                    np9Var.b(bundle2);
                                    break;
                                }
                            }
                            break;
                        case 4:
                            if (obj == null || (obj instanceof Bundle)) {
                                String string = peekData != null ? peekData.getString("error") : null;
                                Bundle bundle3 = (Bundle) obj;
                                if (((np9) sparseArray.get(i3)) != null) {
                                    sparseArray.remove(i3);
                                    np9.a(string, bundle3);
                                    break;
                                }
                            }
                            break;
                        case 5:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle4 = (Bundle) obj;
                                if (kp9Var.f != 0) {
                                    ww4 a2 = ww4.a(bundle4);
                                    if (qp9Var.H == kp9Var) {
                                        qp9Var.g(a2);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 6:
                            if (!(obj instanceof Bundle)) {
                                Log.w("MediaRouteProviderProxy", "No further information on the dynamic group controller");
                                break;
                            } else {
                                Bundle bundle5 = (Bundle) obj;
                                np9 np9Var2 = (np9) sparseArray.get(i3);
                                if (!bundle5.containsKey("routeId")) {
                                    np9Var2.getClass();
                                    np9.a("DynamicGroupRouteController is created without valid route id.", bundle5);
                                    break;
                                } else {
                                    sparseArray.remove(i3);
                                    np9Var2.b(bundle5);
                                    break;
                                }
                            }
                        case 7:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle6 = (Bundle) obj;
                                if (kp9Var.f != 0) {
                                    Bundle bundle7 = (Bundle) bundle6.getParcelable("groupRoute");
                                    t77 t77Var = bundle7 != null ? new t77(bundle7) : null;
                                    ArrayList parcelableArrayList = bundle6.getParcelableArrayList("dynamicRoutes");
                                    ArrayList arrayList2 = new ArrayList();
                                    int size2 = parcelableArrayList.size();
                                    int i7 = 0;
                                    while (i7 < size2) {
                                        Object obj2 = parcelableArrayList.get(i7);
                                        i7++;
                                        Bundle bundle8 = (Bundle) obj2;
                                        if (bundle8 == null) {
                                            n87Var = null;
                                        } else {
                                            Bundle bundle9 = bundle8.getBundle("mrDescriptor");
                                            n87Var = new n87(bundle9 != null ? new t77(bundle9) : null, bundle8.getInt("selectionState", 1), bundle8.getBoolean("isUnselectable", false), bundle8.getBoolean("isGroupable", false), bundle8.getBoolean("isTransferable", false));
                                        }
                                        arrayList2.add(n87Var);
                                    }
                                    if (qp9Var.H == kp9Var) {
                                        int size3 = arrayList.size();
                                        while (true) {
                                            if (i5 < size3) {
                                                Object obj3 = arrayList.get(i5);
                                                i5++;
                                                lp9 lp9Var3 = (lp9) obj3;
                                                if (lp9Var3.a() == i4) {
                                                    lp9Var2 = lp9Var3;
                                                }
                                            }
                                        }
                                        if (lp9Var2 instanceof op9) {
                                            ((op9) lp9Var2).l(t77Var, arrayList2);
                                            break;
                                        }
                                    }
                                }
                            }
                            break;
                        case 8:
                            if (qp9Var.H == kp9Var) {
                                int size4 = arrayList.size();
                                while (true) {
                                    if (i5 < size4) {
                                        Object obj4 = arrayList.get(i5);
                                        i5++;
                                        lp9 lp9Var4 = (lp9) obj4;
                                        if (lp9Var4.a() == i4) {
                                            lp9Var = lp9Var4;
                                        }
                                    }
                                }
                                uj9 uj9Var = qp9Var.J;
                                if (uj9Var != null && (lp9Var instanceof p87)) {
                                    p87 p87Var = (p87) lp9Var;
                                    ob5 ob5Var = (ob5) ((el3) uj9Var.b).c;
                                    if (ob5Var.e == p87Var) {
                                        ob5Var.i(ob5Var.c(), 2);
                                    }
                                }
                                arrayList.remove(lp9Var);
                                lp9Var.c();
                                qp9Var.r();
                                break;
                            }
                            break;
                    }
                    int i8 = qp9.K;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ de() {
    }
}
