// default package

import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class qc extends Handler {
    public final /* synthetic */ byte a = 0;
    public WeakReference b;

    public qc(hb9 hb9Var) {
        this.b = new WeakReference(hb9Var);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        cx6 cx6Var;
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
                hb9 hb9Var = (hb9) this.b.get();
                if (hb9Var != null) {
                    SparseArray sparseArray = hb9Var.n;
                    nb9 nb9Var = hb9Var.r;
                    ArrayList arrayList = nb9Var.w;
                    int i2 = message.what;
                    int i3 = message.arg1;
                    int i4 = message.arg2;
                    Object obj = message.obj;
                    Bundle peekData = message.peekData();
                    int i5 = 0;
                    ib9 ib9Var = null;
                    ib9 ib9Var2 = null;
                    switch (i2) {
                        case 0:
                            if (i3 == hb9Var.h) {
                                hb9Var.h = 0;
                                if (nb9Var.E == hb9Var) {
                                    nb9Var.q();
                                }
                            }
                            if (((kb9) sparseArray.get(i3)) != null) {
                                sparseArray.remove(i3);
                                kb9.a(null, null);
                                break;
                            }
                            break;
                        case 2:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle = (Bundle) obj;
                                if (hb9Var.f == 0 && i3 == hb9Var.h && i4 >= 1) {
                                    hb9Var.h = 0;
                                    hb9Var.f = i4;
                                    dp4 a = dp4.a(bundle);
                                    if (nb9Var.E == hb9Var) {
                                        nb9Var.g(a);
                                    }
                                    if (nb9Var.E == hb9Var) {
                                        nb9Var.F = true;
                                        int size = arrayList.size();
                                        while (i5 < size) {
                                            ((ib9) arrayList.get(i5)).b(nb9Var.E);
                                            i5++;
                                        }
                                        kw6 kw6Var = (kw6) nb9Var.h;
                                        if (kw6Var != null) {
                                            hb9 hb9Var2 = nb9Var.E;
                                            int i6 = hb9Var2.d;
                                            hb9Var2.d = i6 + 1;
                                            hb9Var2.b(10, i6, 0, kw6Var.a, null);
                                            break;
                                        }
                                    }
                                }
                            }
                            break;
                        case 3:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle2 = (Bundle) obj;
                                kb9 kb9Var = (kb9) sparseArray.get(i3);
                                if (kb9Var != null) {
                                    sparseArray.remove(i3);
                                    kb9Var.b(bundle2);
                                    break;
                                }
                            }
                            break;
                        case 4:
                            if (obj == null || (obj instanceof Bundle)) {
                                String string = peekData != null ? peekData.getString("error") : null;
                                Bundle bundle3 = (Bundle) obj;
                                if (((kb9) sparseArray.get(i3)) != null) {
                                    sparseArray.remove(i3);
                                    kb9.a(string, bundle3);
                                    break;
                                }
                            }
                            break;
                        case 5:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle4 = (Bundle) obj;
                                if (hb9Var.f != 0) {
                                    dp4 a2 = dp4.a(bundle4);
                                    if (nb9Var.E == hb9Var) {
                                        nb9Var.g(a2);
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
                                kb9 kb9Var2 = (kb9) sparseArray.get(i3);
                                if (!bundle5.containsKey("routeId")) {
                                    kb9Var2.getClass();
                                    kb9.a("DynamicGroupRouteController is created without valid route id.", bundle5);
                                    break;
                                } else {
                                    sparseArray.remove(i3);
                                    kb9Var2.b(bundle5);
                                    break;
                                }
                            }
                        case 7:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle6 = (Bundle) obj;
                                if (hb9Var.f != 0) {
                                    Bundle bundle7 = (Bundle) bundle6.getParcelable("groupRoute");
                                    iw6 iw6Var = bundle7 != null ? new iw6(bundle7) : null;
                                    ArrayList parcelableArrayList = bundle6.getParcelableArrayList("dynamicRoutes");
                                    ArrayList arrayList2 = new ArrayList();
                                    int size2 = parcelableArrayList.size();
                                    int i7 = 0;
                                    while (i7 < size2) {
                                        Object obj2 = parcelableArrayList.get(i7);
                                        i7++;
                                        Bundle bundle8 = (Bundle) obj2;
                                        if (bundle8 == null) {
                                            cx6Var = null;
                                        } else {
                                            Bundle bundle9 = bundle8.getBundle("mrDescriptor");
                                            cx6Var = new cx6(bundle9 != null ? new iw6(bundle9) : null, bundle8.getInt("selectionState", 1), bundle8.getBoolean("isUnselectable", false), bundle8.getBoolean("isGroupable", false), bundle8.getBoolean("isTransferable", false));
                                        }
                                        arrayList2.add(cx6Var);
                                    }
                                    if (nb9Var.E == hb9Var) {
                                        int size3 = arrayList.size();
                                        while (true) {
                                            if (i5 < size3) {
                                                Object obj3 = arrayList.get(i5);
                                                i5++;
                                                ib9 ib9Var3 = (ib9) obj3;
                                                if (ib9Var3.a() == i4) {
                                                    ib9Var2 = ib9Var3;
                                                }
                                            }
                                        }
                                        if (ib9Var2 instanceof lb9) {
                                            ((lb9) ib9Var2).l(iw6Var, arrayList2);
                                            break;
                                        }
                                    }
                                }
                            }
                            break;
                        case 8:
                            if (nb9Var.E == hb9Var) {
                                int size4 = arrayList.size();
                                while (true) {
                                    if (i5 < size4) {
                                        Object obj4 = arrayList.get(i5);
                                        i5++;
                                        ib9 ib9Var4 = (ib9) obj4;
                                        if (ib9Var4.a() == i4) {
                                            ib9Var = ib9Var4;
                                        }
                                    }
                                }
                                t08 t08Var = nb9Var.G;
                                if (t08Var != null && (ib9Var instanceof ex6)) {
                                    ex6 ex6Var = (ex6) ib9Var;
                                    x05 x05Var = (x05) ((hf3) t08Var.b).c;
                                    if (x05Var.e == ex6Var) {
                                        x05Var.i(x05Var.c(), 2);
                                    }
                                }
                                arrayList.remove(ib9Var);
                                ib9Var.c();
                                nb9Var.r();
                                break;
                            }
                            break;
                    }
                    int i8 = nb9.H;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ qc() {
    }
}
