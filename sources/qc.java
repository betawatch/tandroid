// default package

import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class qc extends Handler {
    public final /* synthetic */ byte a = 0;
    public WeakReference b;

    public qc(sd9 sd9Var) {
        this.b = new WeakReference(sd9Var);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        cz6 cz6Var;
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
                sd9 sd9Var = (sd9) this.b.get();
                if (sd9Var != null) {
                    SparseArray sparseArray = sd9Var.n;
                    yd9 yd9Var = sd9Var.r;
                    ArrayList arrayList = yd9Var.w;
                    int i2 = message.what;
                    int i3 = message.arg1;
                    int i4 = message.arg2;
                    Object obj = message.obj;
                    Bundle peekData = message.peekData();
                    int i5 = 0;
                    td9 td9Var = null;
                    td9 td9Var2 = null;
                    switch (i2) {
                        case 0:
                            if (i3 == sd9Var.h) {
                                sd9Var.h = 0;
                                if (yd9Var.E == sd9Var) {
                                    yd9Var.q();
                                }
                            }
                            if (((vd9) sparseArray.get(i3)) != null) {
                                sparseArray.remove(i3);
                                vd9.a(null, null);
                                break;
                            }
                            break;
                        case 2:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle = (Bundle) obj;
                                if (sd9Var.f == 0 && i3 == sd9Var.h && i4 >= 1) {
                                    sd9Var.h = 0;
                                    sd9Var.f = i4;
                                    fq4 a = fq4.a(bundle);
                                    if (yd9Var.E == sd9Var) {
                                        yd9Var.g(a);
                                    }
                                    if (yd9Var.E == sd9Var) {
                                        yd9Var.F = true;
                                        int size = arrayList.size();
                                        while (i5 < size) {
                                            ((td9) arrayList.get(i5)).b(yd9Var.E);
                                            i5++;
                                        }
                                        ky6 ky6Var = (ky6) yd9Var.h;
                                        if (ky6Var != null) {
                                            sd9 sd9Var2 = yd9Var.E;
                                            int i6 = sd9Var2.d;
                                            sd9Var2.d = i6 + 1;
                                            sd9Var2.b(10, i6, 0, ky6Var.a, null);
                                            break;
                                        }
                                    }
                                }
                            }
                            break;
                        case 3:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle2 = (Bundle) obj;
                                vd9 vd9Var = (vd9) sparseArray.get(i3);
                                if (vd9Var != null) {
                                    sparseArray.remove(i3);
                                    vd9Var.b(bundle2);
                                    break;
                                }
                            }
                            break;
                        case 4:
                            if (obj == null || (obj instanceof Bundle)) {
                                String string = peekData != null ? peekData.getString("error") : null;
                                Bundle bundle3 = (Bundle) obj;
                                if (((vd9) sparseArray.get(i3)) != null) {
                                    sparseArray.remove(i3);
                                    vd9.a(string, bundle3);
                                    break;
                                }
                            }
                            break;
                        case 5:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle4 = (Bundle) obj;
                                if (sd9Var.f != 0) {
                                    fq4 a2 = fq4.a(bundle4);
                                    if (yd9Var.E == sd9Var) {
                                        yd9Var.g(a2);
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
                                vd9 vd9Var2 = (vd9) sparseArray.get(i3);
                                if (!bundle5.containsKey("routeId")) {
                                    vd9Var2.getClass();
                                    vd9.a("DynamicGroupRouteController is created without valid route id.", bundle5);
                                    break;
                                } else {
                                    sparseArray.remove(i3);
                                    vd9Var2.b(bundle5);
                                    break;
                                }
                            }
                        case 7:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle6 = (Bundle) obj;
                                if (sd9Var.f != 0) {
                                    Bundle bundle7 = (Bundle) bundle6.getParcelable("groupRoute");
                                    iy6 iy6Var = bundle7 != null ? new iy6(bundle7) : null;
                                    ArrayList parcelableArrayList = bundle6.getParcelableArrayList("dynamicRoutes");
                                    ArrayList arrayList2 = new ArrayList();
                                    int size2 = parcelableArrayList.size();
                                    int i7 = 0;
                                    while (i7 < size2) {
                                        Object obj2 = parcelableArrayList.get(i7);
                                        i7++;
                                        Bundle bundle8 = (Bundle) obj2;
                                        if (bundle8 == null) {
                                            cz6Var = null;
                                        } else {
                                            Bundle bundle9 = bundle8.getBundle("mrDescriptor");
                                            cz6Var = new cz6(bundle9 != null ? new iy6(bundle9) : null, bundle8.getInt("selectionState", 1), bundle8.getBoolean("isUnselectable", false), bundle8.getBoolean("isGroupable", false), bundle8.getBoolean("isTransferable", false));
                                        }
                                        arrayList2.add(cz6Var);
                                    }
                                    if (yd9Var.E == sd9Var) {
                                        int size3 = arrayList.size();
                                        while (true) {
                                            if (i5 < size3) {
                                                Object obj3 = arrayList.get(i5);
                                                i5++;
                                                td9 td9Var3 = (td9) obj3;
                                                if (td9Var3.a() == i4) {
                                                    td9Var2 = td9Var3;
                                                }
                                            }
                                        }
                                        if (td9Var2 instanceof wd9) {
                                            ((wd9) td9Var2).l(iy6Var, arrayList2);
                                            break;
                                        }
                                    }
                                }
                            }
                            break;
                        case 8:
                            if (yd9Var.E == sd9Var) {
                                int size4 = arrayList.size();
                                while (true) {
                                    if (i5 < size4) {
                                        Object obj4 = arrayList.get(i5);
                                        i5++;
                                        td9 td9Var4 = (td9) obj4;
                                        if (td9Var4.a() == i4) {
                                            td9Var = td9Var4;
                                        }
                                    }
                                }
                                d38 d38Var = yd9Var.G;
                                if (d38Var != null && (td9Var instanceof ez6)) {
                                    ez6 ez6Var = (ez6) td9Var;
                                    q25 q25Var = (q25) ((dg3) d38Var.b).c;
                                    if (q25Var.e == ez6Var) {
                                        q25Var.i(q25Var.c(), 2);
                                    }
                                }
                                arrayList.remove(td9Var);
                                td9Var.c();
                                yd9Var.r();
                                break;
                            }
                            break;
                    }
                    int i8 = yd9.H;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ qc() {
    }
}
