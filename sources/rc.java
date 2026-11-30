// default package

import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class rc extends Handler {
    public final /* synthetic */ byte a = 0;
    public WeakReference b;

    public rc(oc9 oc9Var) {
        this.b = new WeakReference(oc9Var);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        ey6 ey6Var;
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
                oc9 oc9Var = (oc9) this.b.get();
                if (oc9Var != null) {
                    SparseArray sparseArray = oc9Var.n;
                    uc9 uc9Var = oc9Var.r;
                    ArrayList arrayList = uc9Var.w;
                    int i2 = message.what;
                    int i3 = message.arg1;
                    int i4 = message.arg2;
                    Object obj = message.obj;
                    Bundle peekData = message.peekData();
                    int i5 = 0;
                    pc9 pc9Var = null;
                    pc9 pc9Var2 = null;
                    switch (i2) {
                        case 0:
                            if (i3 == oc9Var.h) {
                                oc9Var.h = 0;
                                if (uc9Var.E == oc9Var) {
                                    uc9Var.q();
                                }
                            }
                            if (((rc9) sparseArray.get(i3)) != null) {
                                sparseArray.remove(i3);
                                rc9.a(null, null);
                                break;
                            }
                            break;
                        case 2:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle = (Bundle) obj;
                                if (oc9Var.f == 0 && i3 == oc9Var.h && i4 >= 1) {
                                    oc9Var.h = 0;
                                    oc9Var.f = i4;
                                    ip4 a = ip4.a(bundle);
                                    if (uc9Var.E == oc9Var) {
                                        uc9Var.g(a);
                                    }
                                    if (uc9Var.E == oc9Var) {
                                        uc9Var.F = true;
                                        int size = arrayList.size();
                                        while (i5 < size) {
                                            ((pc9) arrayList.get(i5)).b(uc9Var.E);
                                            i5++;
                                        }
                                        mx6 mx6Var = (mx6) uc9Var.h;
                                        if (mx6Var != null) {
                                            oc9 oc9Var2 = uc9Var.E;
                                            int i6 = oc9Var2.d;
                                            oc9Var2.d = i6 + 1;
                                            oc9Var2.b(10, i6, 0, mx6Var.a, null);
                                            break;
                                        }
                                    }
                                }
                            }
                            break;
                        case 3:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle2 = (Bundle) obj;
                                rc9 rc9Var = (rc9) sparseArray.get(i3);
                                if (rc9Var != null) {
                                    sparseArray.remove(i3);
                                    rc9Var.b(bundle2);
                                    break;
                                }
                            }
                            break;
                        case 4:
                            if (obj == null || (obj instanceof Bundle)) {
                                String string = peekData != null ? peekData.getString("error") : null;
                                Bundle bundle3 = (Bundle) obj;
                                if (((rc9) sparseArray.get(i3)) != null) {
                                    sparseArray.remove(i3);
                                    rc9.a(string, bundle3);
                                    break;
                                }
                            }
                            break;
                        case 5:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle4 = (Bundle) obj;
                                if (oc9Var.f != 0) {
                                    ip4 a2 = ip4.a(bundle4);
                                    if (uc9Var.E == oc9Var) {
                                        uc9Var.g(a2);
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
                                rc9 rc9Var2 = (rc9) sparseArray.get(i3);
                                if (!bundle5.containsKey("routeId")) {
                                    rc9Var2.getClass();
                                    rc9.a("DynamicGroupRouteController is created without valid route id.", bundle5);
                                    break;
                                } else {
                                    sparseArray.remove(i3);
                                    rc9Var2.b(bundle5);
                                    break;
                                }
                            }
                        case 7:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle6 = (Bundle) obj;
                                if (oc9Var.f != 0) {
                                    Bundle bundle7 = (Bundle) bundle6.getParcelable("groupRoute");
                                    kx6 kx6Var = bundle7 != null ? new kx6(bundle7) : null;
                                    ArrayList parcelableArrayList = bundle6.getParcelableArrayList("dynamicRoutes");
                                    ArrayList arrayList2 = new ArrayList();
                                    int size2 = parcelableArrayList.size();
                                    int i7 = 0;
                                    while (i7 < size2) {
                                        Object obj2 = parcelableArrayList.get(i7);
                                        i7++;
                                        Bundle bundle8 = (Bundle) obj2;
                                        if (bundle8 == null) {
                                            ey6Var = null;
                                        } else {
                                            Bundle bundle9 = bundle8.getBundle("mrDescriptor");
                                            ey6Var = new ey6(bundle9 != null ? new kx6(bundle9) : null, bundle8.getInt("selectionState", 1), bundle8.getBoolean("isUnselectable", false), bundle8.getBoolean("isGroupable", false), bundle8.getBoolean("isTransferable", false));
                                        }
                                        arrayList2.add(ey6Var);
                                    }
                                    if (uc9Var.E == oc9Var) {
                                        int size3 = arrayList.size();
                                        while (true) {
                                            if (i5 < size3) {
                                                Object obj3 = arrayList.get(i5);
                                                i5++;
                                                pc9 pc9Var3 = (pc9) obj3;
                                                if (pc9Var3.a() == i4) {
                                                    pc9Var2 = pc9Var3;
                                                }
                                            }
                                        }
                                        if (pc9Var2 instanceof sc9) {
                                            ((sc9) pc9Var2).l(kx6Var, arrayList2);
                                            break;
                                        }
                                    }
                                }
                            }
                            break;
                        case 8:
                            if (uc9Var.E == oc9Var) {
                                int size4 = arrayList.size();
                                while (true) {
                                    if (i5 < size4) {
                                        Object obj4 = arrayList.get(i5);
                                        i5++;
                                        pc9 pc9Var4 = (pc9) obj4;
                                        if (pc9Var4.a() == i4) {
                                            pc9Var = pc9Var4;
                                        }
                                    }
                                }
                                o28 o28Var = uc9Var.G;
                                if (o28Var != null && (pc9Var instanceof gy6)) {
                                    gy6 gy6Var = (gy6) pc9Var;
                                    s15 s15Var = (s15) ((kf3) o28Var.b).c;
                                    if (s15Var.e == gy6Var) {
                                        s15Var.i(s15Var.c(), 2);
                                    }
                                }
                                arrayList.remove(pc9Var);
                                pc9Var.c();
                                uc9Var.r();
                                break;
                            }
                            break;
                    }
                    int i8 = uc9.H;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ rc() {
    }
}
