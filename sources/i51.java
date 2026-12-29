// default package

import android.app.Notification;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class i51 implements y97, phg {
    public static final p31 f = new p31();
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:149:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public i51(rx7 rx7Var) {
        Notification.Builder builder;
        String str;
        int i;
        Notification.BubbleMetadata bubbleMetadata;
        int i2;
        Notification.BubbleMetadata bubbleMetadata2;
        ql6 ql6Var;
        Bundle[] bundleArr;
        ArrayList arrayList;
        int i3;
        ArrayList arrayList2;
        this.e = new Bundle();
        this.d = rx7Var;
        Context context = rx7Var.a;
        ArrayList arrayList3 = rx7Var.G;
        ArrayList arrayList4 = rx7Var.c;
        ArrayList arrayList5 = rx7Var.d;
        this.b = context;
        if (Build.VERSION.SDK_INT >= 26) {
            builder = ix5.a(context, rx7Var.y);
            this.c = builder;
        } else {
            builder = new Notification.Builder(context);
            this.c = builder;
        }
        Notification notification = rx7Var.F;
        Context context2 = null;
        builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(rx7Var.e).setContentText(rx7Var.f).setContentInfo(null).setContentIntent(rx7Var.g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(rx7Var.i).setProgress(rx7Var.n, rx7Var.o, rx7Var.p);
        IconCompat iconCompat = rx7Var.h;
        builder.setLargeIcon(iconCompat == null ? null : mrh.a(iconCompat, context));
        builder.setSubText(rx7Var.m).setUsesChronometer(false).setPriority(rx7Var.j);
        ArrayList arrayList6 = rx7Var.b;
        int size = arrayList6.size();
        int i4 = 0;
        while (true) {
            str = "android.support.allowGeneratedReplies";
            if (i4 >= size) {
                break;
            }
            Object obj = arrayList6.get(i4);
            i4++;
            gx7 gx7Var = (gx7) obj;
            IconCompat a = gx7Var.a();
            byte b = gx7Var.f;
            boolean z = gx7Var.d;
            Bundle bundle = gx7Var.a;
            ArrayList arrayList7 = arrayList6;
            int i5 = size;
            Notification.Action.Builder builder2 = new Notification.Action.Builder(a != null ? mrh.a(a, context2) : context2, gx7Var.h, gx7Var.i);
            qj9[] qj9VarArr = gx7Var.c;
            if (qj9VarArr != null) {
                RemoteInput[] a2 = qj9.a(qj9VarArr);
                int length = a2.length;
                int i6 = 0;
                while (i6 < length) {
                    RemoteInput[] remoteInputArr = a2;
                    builder2.addRemoteInput(remoteInputArr[i6]);
                    i6++;
                    a2 = remoteInputArr;
                }
            }
            Bundle bundle2 = new Bundle(bundle);
            bundle2.putBoolean("android.support.allowGeneratedReplies", z);
            int i7 = Build.VERSION.SDK_INT;
            if (i7 >= 24) {
                kj0.n(builder2, z);
            }
            bundle2.putInt("android.support.action.semanticAction", b);
            if (i7 >= 28) {
                sp.A(builder2, b);
            }
            if (i7 >= 29) {
                pe.A(builder2);
            }
            if (i7 >= 31) {
                vz.v(builder2);
            }
            bundle2.putBoolean("android.support.action.showsUserInterface", gx7Var.e);
            builder2.addExtras(bundle2);
            ((Notification.Builder) this.c).addAction(builder2.build());
            arrayList6 = arrayList7;
            size = i5;
            context2 = null;
        }
        Bundle bundle3 = rx7Var.v;
        if (bundle3 != null) {
            ((Bundle) this.e).putAll(bundle3);
        }
        ((Notification.Builder) this.c).setShowWhen(rx7Var.k);
        ((Notification.Builder) this.c).setLocalOnly(rx7Var.t);
        ((Notification.Builder) this.c).setGroup(rx7Var.q);
        ((Notification.Builder) this.c).setSortKey(rx7Var.s);
        ((Notification.Builder) this.c).setGroupSummary(rx7Var.r);
        this.a = rx7Var.C;
        ((Notification.Builder) this.c).setCategory(rx7Var.u);
        ((Notification.Builder) this.c).setColor(rx7Var.w);
        ((Notification.Builder) this.c).setVisibility(rx7Var.x);
        ((Notification.Builder) this.c).setPublicVersion(null);
        ((Notification.Builder) this.c).setSound(notification.sound, notification.audioAttributes);
        if (Build.VERSION.SDK_INT < 28) {
            if (arrayList4 == null) {
                arrayList2 = null;
            } else {
                arrayList2 = new ArrayList(arrayList4.size());
                int size2 = arrayList4.size();
                int i8 = 0;
                while (i8 < size2) {
                    Object obj2 = arrayList4.get(i8);
                    i8++;
                    gh8 gh8Var = (gh8) obj2;
                    CharSequence charSequence = gh8Var.a;
                    String str2 = gh8Var.c;
                    if (str2 == null) {
                        if (charSequence != null) {
                            str2 = "name:" + ((Object) charSequence);
                        } else {
                            str2 = "";
                        }
                    }
                    arrayList2.add(str2);
                }
            }
            if (arrayList2 != null) {
                if (arrayList3 == null) {
                    arrayList3 = arrayList2;
                } else {
                    du duVar = new du(arrayList3.size() + arrayList2.size());
                    duVar.addAll(arrayList2);
                    duVar.addAll(arrayList3);
                    arrayList3 = new ArrayList(duVar);
                }
            }
        }
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            int size3 = arrayList3.size();
            int i9 = 0;
            while (i9 < size3) {
                Object obj3 = arrayList3.get(i9);
                i9++;
                ((Notification.Builder) this.c).addPerson((String) obj3);
            }
        }
        if (arrayList5.size() > 0) {
            Bundle bundle4 = rx7Var.v;
            if (bundle4 == null) {
                bundle4 = new Bundle();
                rx7Var.v = bundle4;
            }
            Bundle bundle5 = bundle4.getBundle("android.car.EXTENSIONS");
            bundle5 = bundle5 == null ? new Bundle() : bundle5;
            Bundle bundle6 = new Bundle(bundle5);
            Bundle bundle7 = new Bundle();
            int i10 = 0;
            while (i10 < arrayList5.size()) {
                String num = Integer.toString(i10);
                gx7 gx7Var2 = (gx7) arrayList5.get(i10);
                Bundle bundle8 = new Bundle();
                IconCompat a3 = gx7Var2.a();
                Bundle bundle9 = gx7Var2.a;
                bundle8.putInt("icon", a3 != null ? a3.g() : 0);
                bundle8.putCharSequence("title", gx7Var2.h);
                bundle8.putParcelable("actionIntent", gx7Var2.i);
                Bundle bundle10 = new Bundle(bundle9);
                bundle10.putBoolean(str, gx7Var2.d);
                bundle8.putBundle("extras", bundle10);
                qj9[] qj9VarArr2 = gx7Var2.c;
                if (qj9VarArr2 == null) {
                    arrayList = arrayList5;
                    i3 = i10;
                    bundleArr = null;
                } else {
                    bundleArr = new Bundle[qj9VarArr2.length];
                    arrayList = arrayList5;
                    i3 = i10;
                    int i11 = 0;
                    while (i11 < qj9VarArr2.length) {
                        qj9 qj9Var = qj9VarArr2[i11];
                        int i12 = i11;
                        Bundle bundle11 = new Bundle();
                        qj9Var.getClass();
                        qj9[] qj9VarArr3 = qj9VarArr2;
                        String str3 = str;
                        bundle11.putString("resultKey", "extra_voice_reply");
                        bundle11.putCharSequence("label", qj9Var.a);
                        bundle11.putCharSequenceArray("choices", null);
                        bundle11.putBoolean("allowFreeFormInput", true);
                        bundle11.putBundle("extras", qj9Var.b);
                        HashSet hashSet = qj9Var.c;
                        if (!hashSet.isEmpty()) {
                            ArrayList<String> arrayList8 = new ArrayList<>(hashSet.size());
                            Iterator it = hashSet.iterator();
                            while (it.hasNext()) {
                                arrayList8.add((String) it.next());
                            }
                            bundle11.putStringArrayList("allowedDataTypes", arrayList8);
                        }
                        bundleArr[i12] = bundle11;
                        i11 = i12 + 1;
                        qj9VarArr2 = qj9VarArr3;
                        str = str3;
                    }
                }
                String str4 = str;
                bundle8.putParcelableArray("remoteInputs", bundleArr);
                bundle8.putBoolean("showsUserInterface", gx7Var2.e);
                bundle8.putInt("semanticAction", gx7Var2.f);
                bundle7.putBundle(num, bundle8);
                i10 = i3 + 1;
                arrayList5 = arrayList;
                str = str4;
            }
            bundle5.putBundle("invisible_actions", bundle7);
            bundle6.putBundle("invisible_actions", bundle7);
            Bundle bundle12 = rx7Var.v;
            Bundle bundle13 = bundle12;
            if (bundle12 == null) {
                Bundle bundle14 = new Bundle();
                rx7Var.v = bundle14;
                bundle13 = bundle14;
            }
            bundle13.putBundle("android.car.EXTENSIONS", bundle5);
            ((Bundle) this.e).putBundle("android.car.EXTENSIONS", bundle6);
        }
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 24) {
            ((Notification.Builder) this.c).setExtras(rx7Var.v);
            kj0.o((Notification.Builder) this.c);
        }
        if (i13 >= 26) {
            ix5.h((Notification.Builder) this.c);
            ix5.j((Notification.Builder) this.c);
            ix5.k((Notification.Builder) this.c, rx7Var.z);
            ix5.l((Notification.Builder) this.c, rx7Var.B);
            ix5.i((Notification.Builder) this.c, rx7Var.C ? 1 : 0);
            if (!TextUtils.isEmpty(rx7Var.y)) {
                bubbleMetadata = null;
                i = 0;
                ((Notification.Builder) this.c).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
                if (i13 >= 28) {
                    int size4 = arrayList4.size();
                    int i14 = i;
                    while (i14 < size4) {
                        Object obj4 = arrayList4.get(i14);
                        i14++;
                        gh8 gh8Var2 = (gh8) obj4;
                        Notification.Builder builder3 = (Notification.Builder) this.c;
                        gh8Var2.getClass();
                        sp.a(builder3, sp.G(gh8Var2));
                    }
                }
                i2 = Build.VERSION.SDK_INT;
                if (i2 >= 29) {
                    return;
                }
                pe.x((Notification.Builder) this.c, rx7Var.D);
                Notification.Builder builder4 = (Notification.Builder) this.c;
                px7 px7Var = rx7Var.E;
                if (px7Var != null) {
                    if (i2 >= 30) {
                        bubbleMetadata2 = ox7.a(px7Var);
                    } else if (i2 == 29) {
                        bubbleMetadata2 = nx7.a(px7Var);
                    }
                    pe.z(builder4, bubbleMetadata2);
                    ql6Var = rx7Var.A;
                    if (ql6Var == null) {
                        pe.E((Notification.Builder) this.c, ql6Var.b);
                        return;
                    }
                    return;
                }
                bubbleMetadata2 = bubbleMetadata;
                pe.z(builder4, bubbleMetadata2);
                ql6Var = rx7Var.A;
                if (ql6Var == null) {
                }
            }
        }
        i = 0;
        bubbleMetadata = null;
        if (i13 >= 28) {
        }
        i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
        }
    }

    public static void o(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -4;
    }

    @Override // y97
    public final boolean a() {
        return true;
    }

    @Override // y97
    public final void b(pva pvaVar, r7 r7Var) {
        this.a = pvaVar != null;
    }

    @Override // y97
    public final boolean c(r7 r7Var, RectF rectF) {
        LinearLayout linearLayout = (LinearLayout) this.b;
        rectF.set(0.0f, 0.0f, linearLayout.getWidth(), linearLayout.getHeight());
        return true;
    }

    @Override // y97
    public final boolean d() {
        return false;
    }

    @Override // phg
    public final ArrayList e(bx5 bx5Var) {
        Bitmap createBitmap;
        if (((btg) this.e) == null) {
            zzb();
        }
        if (((btg) this.e) == null) {
            throw new eo7("Waiting for the image labeling module to be downloaded. Please wait.", 14);
        }
        Bitmap bitmap = bx5Var.a;
        ryh.h(bitmap);
        int i = bx5Var.d;
        int i2 = bx5Var.b;
        int i3 = bx5Var.c;
        if (i == 0) {
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3);
        } else {
            Matrix matrix = new Matrix();
            matrix.postRotate(i);
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3, matrix, true);
        }
        try {
            btg btgVar = (btg) this.e;
            ryh.h(btgVar);
            u08 u08Var = new u08(createBitmap);
            Parcel R = btgVar.R();
            int i4 = vmg.a;
            R.writeStrongBinder(u08Var);
            R.writeInt(1);
            int r = n0i.r(R, 20293);
            n0i.q(R, 2, 4);
            R.writeInt(-1);
            n0i.s(R, r);
            Parcel T = btgVar.T(R, 1);
            yhh[] yhhVarArr = (yhh[]) T.createTypedArray(yhh.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            for (yhh yhhVar : yhhVarArr) {
                arrayList.add(new at5(yhhVar.c, yhhVar.d, yhhVar.b, yhhVar.a));
            }
            return arrayList;
        } catch (RemoteException e) {
            throw new eo7("Failed to run legacy image labeler.", e);
        }
    }

    @Override // y97
    public final boolean f() {
        return false;
    }

    @Override // y97
    public final boolean g(r7 r7Var) {
        return false;
    }

    @Override // y97
    public final int getButtonsGlassBackgroundColor() {
        nn0 nn0Var = (nn0) ((m25) this.d).b;
        return nn0Var.a(nn0Var.e);
    }

    @Override // y97
    public final an0 getButtonsGlassColorProvider() {
        return (m25) this.d;
    }

    @Override // y97
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // y97
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // y97
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // y97
    public final an0 getMenuGlassColorProvider() {
        return (m25) this.d;
    }

    @Override // y97
    public final View getMenuHostView() {
        return (LinearLayout) this.b;
    }

    @Override // y97
    public final int getMenuLiftedClipTop() {
        return 0;
    }

    @Override // y97
    public final View getMenuLiftedView() {
        return null;
    }

    @Override // y97
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // y97
    public final ule getMenuResourcesProvider() {
        return ((n25) this.e).d;
    }

    @Override // y97
    public final int getMenuRise() {
        return 0;
    }

    @Override // y97
    public final int getMenuShiftX() {
        return 0;
    }

    @Override // y97
    public final int getMenuShiftY() {
        return 0;
    }

    @Override // y97
    public final View getMenuView() {
        return null;
    }

    @Override // y97
    public final pva getOpenMenuOverlay() {
        if (this.a) {
            return (pva) this.c;
        }
        return null;
    }

    @Override // y97
    public final boolean h() {
        return true;
    }

    @Override // y97
    public final boolean i() {
        return true;
    }

    @Override // y97
    public final /* synthetic */ float j(RectF rectF) {
        zt6.a(this, rectF);
        return 0.0f;
    }

    @Override // y97
    public final boolean k() {
        return false;
    }

    @Override // y97
    public final boolean l(r7 r7Var) {
        return true;
    }

    @Override // y97
    public final in0 m(pva pvaVar) {
        in0 c = ((n25) this.e).c.e.c(pvaVar, null, false);
        c.q((m25) this.d);
        nu8.s(c, nm.M(14.0f), 6.0f);
        return c;
    }

    @Override // y97
    public final boolean n() {
        return false;
    }

    @Override // y97
    public final void setMenuGlassFrostedProgress(float f2) {
        b75 b75Var = ((n25) this.e).c.f;
        if (b75Var != null) {
            b75Var.k(f2);
        }
        ((m25) this.d).a = f2;
    }

    @Override // phg
    public final void zzb() {
        wbh fzgVar;
        String str = (String) this.d;
        Context context = (Context) this.b;
        Log.d("LegacyLabelDelegate", "Try to load legacy label module.");
        if (((btg) this.e) == null) {
            try {
                IBinder b = lw3.c(context, lw3.b, str).b("com.google.android.gms.vision.label.ChimeraNativeImageLabelerCreator");
                int i = m4h.b;
                if (b == null) {
                    fzgVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator");
                    fzgVar = queryLocalInterface instanceof wbh ? (wbh) queryLocalInterface : new fzg(b, "com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator", (byte) 7);
                }
                btg Z = ((fzg) fzgVar).Z(new u08(context), (lsh) this.c);
                this.e = Z;
                if (Z != null || this.a) {
                    return;
                }
                Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                l48.a(context);
                this.a = true;
            } catch (RemoteException e) {
                throw new eo7("Failed to create legacy image labeler.", e);
            } catch (iw3 e2) {
                if (str.equals("com.google.android.gms.vision.dynamite")) {
                    throw new eo7("Failed to load deprecated vision dynamite module.", e2);
                }
                if (this.a) {
                    return;
                }
                Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                l48.a(context);
                this.a = true;
            }
        }
    }

    @Override // phg
    public final void zzc() {
        btg btgVar = (btg) this.e;
        if (btgVar != null) {
            try {
                btgVar.V(btgVar.R(), 2);
            } catch (RemoteException e) {
                Log.e("LegacyLabelDelegate", "Failed to release legacy image labeler.", e);
            }
            this.e = null;
        }
    }

    public i51(Context context, dt5 dt5Var) {
        this.b = context;
        Locale.getDefault().getLanguage().equals(Locale.ENGLISH.getLanguage());
        this.c = new lsh(1, -1, dt5Var.a, 1);
        w75.b.getClass();
        this.d = p85.a(context) >= 200400000 ? "com.google.android.gms.vision.ica" : "com.google.android.gms.vision.dynamite";
    }

    public i51(xb4 xb4Var, et4 et4Var, bre breVar, yji yjiVar, boolean z) {
        this.b = xb4Var;
        this.c = et4Var;
        this.d = breVar;
        this.e = yjiVar;
        this.a = z;
    }

    public i51(n25 n25Var, LinearLayout linearLayout, pva pvaVar) {
        this.e = n25Var;
        this.d = new m25(awg.m(n25Var.d));
        this.b = linearLayout;
        this.c = pvaVar;
    }
}
