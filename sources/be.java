// default package

import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class be extends Handler {
    public final /* synthetic */ byte a = 0;
    public WeakReference b;

    public be(t99 t99Var) {
        this.b = new WeakReference(t99Var);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        fx6 fx6Var;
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
                t99 t99Var = (t99) this.b.get();
                if (t99Var != null) {
                    SparseArray sparseArray = t99Var.n;
                    z99 z99Var = t99Var.r;
                    ArrayList arrayList = z99Var.w;
                    int i2 = message.what;
                    int i3 = message.arg1;
                    int i4 = message.arg2;
                    Object obj = message.obj;
                    Bundle peekData = message.peekData();
                    int i5 = 0;
                    u99 u99Var = null;
                    u99 u99Var2 = null;
                    switch (i2) {
                        case 0:
                            if (i3 == t99Var.h) {
                                t99Var.h = 0;
                                if (z99Var.H == t99Var) {
                                    z99Var.q();
                                }
                            }
                            if (((w99) sparseArray.get(i3)) != null) {
                                sparseArray.remove(i3);
                                w99.a(null, null);
                                break;
                            }
                            break;
                        case 2:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle = (Bundle) obj;
                                if (t99Var.f == 0 && i3 == t99Var.h && i4 >= 1) {
                                    t99Var.h = 0;
                                    t99Var.f = i4;
                                    ro4 a = ro4.a(bundle);
                                    if (z99Var.H == t99Var) {
                                        z99Var.g(a);
                                    }
                                    if (z99Var.H == t99Var) {
                                        z99Var.I = true;
                                        int size = arrayList.size();
                                        while (i5 < size) {
                                            ((u99) arrayList.get(i5)).b(z99Var.H);
                                            i5++;
                                        }
                                        nw6 nw6Var = (nw6) z99Var.h;
                                        if (nw6Var != null) {
                                            t99 t99Var2 = z99Var.H;
                                            int i6 = t99Var2.d;
                                            t99Var2.d = i6 + 1;
                                            t99Var2.b(10, i6, 0, nw6Var.a, null);
                                            break;
                                        }
                                    }
                                }
                            }
                            break;
                        case 3:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle2 = (Bundle) obj;
                                w99 w99Var = (w99) sparseArray.get(i3);
                                if (w99Var != null) {
                                    sparseArray.remove(i3);
                                    w99Var.b(bundle2);
                                    break;
                                }
                            }
                            break;
                        case 4:
                            if (obj == null || (obj instanceof Bundle)) {
                                String string = peekData != null ? peekData.getString("error") : null;
                                Bundle bundle3 = (Bundle) obj;
                                if (((w99) sparseArray.get(i3)) != null) {
                                    sparseArray.remove(i3);
                                    w99.a(string, bundle3);
                                    break;
                                }
                            }
                            break;
                        case 5:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle4 = (Bundle) obj;
                                if (t99Var.f != 0) {
                                    ro4 a2 = ro4.a(bundle4);
                                    if (z99Var.H == t99Var) {
                                        z99Var.g(a2);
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
                                w99 w99Var2 = (w99) sparseArray.get(i3);
                                if (!bundle5.containsKey("routeId")) {
                                    w99Var2.getClass();
                                    w99.a("DynamicGroupRouteController is created without valid route id.", bundle5);
                                    break;
                                } else {
                                    sparseArray.remove(i3);
                                    w99Var2.b(bundle5);
                                    break;
                                }
                            }
                        case 7:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle6 = (Bundle) obj;
                                if (t99Var.f != 0) {
                                    Bundle bundle7 = (Bundle) bundle6.getParcelable("groupRoute");
                                    lw6 lw6Var = bundle7 != null ? new lw6(bundle7) : null;
                                    ArrayList parcelableArrayList = bundle6.getParcelableArrayList("dynamicRoutes");
                                    ArrayList arrayList2 = new ArrayList();
                                    int size2 = parcelableArrayList.size();
                                    int i7 = 0;
                                    while (i7 < size2) {
                                        Object obj2 = parcelableArrayList.get(i7);
                                        i7++;
                                        Bundle bundle8 = (Bundle) obj2;
                                        if (bundle8 == null) {
                                            fx6Var = null;
                                        } else {
                                            Bundle bundle9 = bundle8.getBundle("mrDescriptor");
                                            fx6Var = new fx6(bundle9 != null ? new lw6(bundle9) : null, bundle8.getInt("selectionState", 1), bundle8.getBoolean("isUnselectable", false), bundle8.getBoolean("isGroupable", false), bundle8.getBoolean("isTransferable", false));
                                        }
                                        arrayList2.add(fx6Var);
                                    }
                                    if (z99Var.H == t99Var) {
                                        int size3 = arrayList.size();
                                        while (true) {
                                            if (i5 < size3) {
                                                Object obj3 = arrayList.get(i5);
                                                i5++;
                                                u99 u99Var3 = (u99) obj3;
                                                if (u99Var3.a() == i4) {
                                                    u99Var2 = u99Var3;
                                                }
                                            }
                                        }
                                        if (u99Var2 instanceof x99) {
                                            ((x99) u99Var2).l(lw6Var, arrayList2);
                                            break;
                                        }
                                    }
                                }
                            }
                            break;
                        case 8:
                            if (z99Var.H == t99Var) {
                                int size4 = arrayList.size();
                                while (true) {
                                    if (i5 < size4) {
                                        Object obj4 = arrayList.get(i5);
                                        i5++;
                                        u99 u99Var4 = (u99) obj4;
                                        if (u99Var4.a() == i4) {
                                            u99Var = u99Var4;
                                        }
                                    }
                                }
                                jx8 jx8Var = z99Var.J;
                                if (jx8Var != null && (u99Var instanceof hx6)) {
                                    hx6 hx6Var = (hx6) u99Var;
                                    x25 x25Var = (x25) ((pf3) jx8Var.b).c;
                                    if (x25Var.e == hx6Var) {
                                        x25Var.i(x25Var.c(), 2);
                                    }
                                }
                                arrayList.remove(u99Var);
                                u99Var.c();
                                z99Var.r();
                                break;
                            }
                            break;
                    }
                    int i8 = z99.K;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ be() {
    }
}
