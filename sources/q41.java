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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class q41 implements o37, zog {
    public static final y21 f = new y21();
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
    public q41(wq7 wq7Var) {
        Notification.Builder builder;
        String str;
        int i;
        Notification.BubbleMetadata bubbleMetadata;
        int i2;
        Notification.BubbleMetadata bubbleMetadata2;
        uf6 uf6Var;
        Bundle[] bundleArr;
        ArrayList arrayList;
        int i3;
        ArrayList arrayList2;
        this.e = new Bundle();
        this.d = wq7Var;
        Context context = wq7Var.a;
        ArrayList arrayList3 = wq7Var.G;
        ArrayList arrayList4 = wq7Var.c;
        ArrayList arrayList5 = wq7Var.d;
        this.b = context;
        if (Build.VERSION.SDK_INT >= 26) {
            builder = zr5.a(context, wq7Var.y);
            this.c = builder;
        } else {
            builder = new Notification.Builder(context);
            this.c = builder;
        }
        Notification notification = wq7Var.F;
        Context context2 = null;
        builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(wq7Var.e).setContentText(wq7Var.f).setContentInfo(null).setContentIntent(wq7Var.g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(wq7Var.i).setProgress(wq7Var.n, wq7Var.o, wq7Var.p);
        IconCompat iconCompat = wq7Var.h;
        builder.setLargeIcon(iconCompat == null ? null : t0i.a(iconCompat, context));
        builder.setSubText(wq7Var.m).setUsesChronometer(false).setPriority(wq7Var.j);
        ArrayList arrayList6 = wq7Var.b;
        int size = arrayList6.size();
        int i4 = 0;
        while (true) {
            str = "android.support.allowGeneratedReplies";
            if (i4 >= size) {
                break;
            }
            Object obj = arrayList6.get(i4);
            i4++;
            lq7 lq7Var = (lq7) obj;
            IconCompat a = lq7Var.a();
            byte b = lq7Var.f;
            boolean z = lq7Var.d;
            Bundle bundle = lq7Var.a;
            ArrayList arrayList7 = arrayList6;
            int i5 = size;
            Notification.Action.Builder builder2 = new Notification.Action.Builder(a != null ? t0i.a(a, context2) : context2, lq7Var.h, lq7Var.i);
            na9[] na9VarArr = lq7Var.c;
            if (na9VarArr != null) {
                RemoteInput[] a2 = na9.a(na9VarArr);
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
                dj0.w(builder2, z);
            }
            bundle2.putInt("android.support.action.semanticAction", b);
            if (i7 >= 28) {
                up.C(builder2, b);
            }
            if (i7 >= 29) {
                re.A(builder2);
            }
            if (i7 >= 31) {
                qz.v(builder2);
            }
            bundle2.putBoolean("android.support.action.showsUserInterface", lq7Var.e);
            builder2.addExtras(bundle2);
            ((Notification.Builder) this.c).addAction(builder2.build());
            arrayList6 = arrayList7;
            size = i5;
            context2 = null;
        }
        Bundle bundle3 = wq7Var.v;
        if (bundle3 != null) {
            ((Bundle) this.e).putAll(bundle3);
        }
        ((Notification.Builder) this.c).setShowWhen(wq7Var.k);
        ((Notification.Builder) this.c).setLocalOnly(wq7Var.t);
        ((Notification.Builder) this.c).setGroup(wq7Var.q);
        ((Notification.Builder) this.c).setSortKey(wq7Var.s);
        ((Notification.Builder) this.c).setGroupSummary(wq7Var.r);
        this.a = wq7Var.C;
        ((Notification.Builder) this.c).setCategory(wq7Var.u);
        ((Notification.Builder) this.c).setColor(wq7Var.w);
        ((Notification.Builder) this.c).setVisibility(wq7Var.x);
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
                    t98 t98Var = (t98) obj2;
                    CharSequence charSequence = t98Var.a;
                    String str2 = t98Var.c;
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
                    eu euVar = new eu(arrayList3.size() + arrayList2.size());
                    euVar.addAll(arrayList2);
                    euVar.addAll(arrayList3);
                    arrayList3 = new ArrayList(euVar);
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
            Bundle bundle4 = wq7Var.v;
            if (bundle4 == null) {
                bundle4 = new Bundle();
                wq7Var.v = bundle4;
            }
            Bundle bundle5 = bundle4.getBundle("android.car.EXTENSIONS");
            bundle5 = bundle5 == null ? new Bundle() : bundle5;
            Bundle bundle6 = new Bundle(bundle5);
            Bundle bundle7 = new Bundle();
            int i10 = 0;
            while (i10 < arrayList5.size()) {
                String num = Integer.toString(i10);
                lq7 lq7Var2 = (lq7) arrayList5.get(i10);
                Bundle bundle8 = new Bundle();
                IconCompat a3 = lq7Var2.a();
                Bundle bundle9 = lq7Var2.a;
                bundle8.putInt("icon", a3 != null ? a3.g() : 0);
                bundle8.putCharSequence("title", lq7Var2.h);
                bundle8.putParcelable("actionIntent", lq7Var2.i);
                Bundle bundle10 = new Bundle(bundle9);
                bundle10.putBoolean(str, lq7Var2.d);
                bundle8.putBundle("extras", bundle10);
                na9[] na9VarArr2 = lq7Var2.c;
                if (na9VarArr2 == null) {
                    arrayList = arrayList5;
                    i3 = i10;
                    bundleArr = null;
                } else {
                    bundleArr = new Bundle[na9VarArr2.length];
                    arrayList = arrayList5;
                    i3 = i10;
                    int i11 = 0;
                    while (i11 < na9VarArr2.length) {
                        na9 na9Var = na9VarArr2[i11];
                        int i12 = i11;
                        Bundle bundle11 = new Bundle();
                        na9Var.getClass();
                        na9[] na9VarArr3 = na9VarArr2;
                        String str3 = str;
                        bundle11.putString("resultKey", "extra_voice_reply");
                        bundle11.putCharSequence("label", na9Var.a);
                        bundle11.putCharSequenceArray("choices", null);
                        bundle11.putBoolean("allowFreeFormInput", true);
                        bundle11.putBundle("extras", na9Var.b);
                        HashSet hashSet = na9Var.c;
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
                        na9VarArr2 = na9VarArr3;
                        str = str3;
                    }
                }
                String str4 = str;
                bundle8.putParcelableArray("remoteInputs", bundleArr);
                bundle8.putBoolean("showsUserInterface", lq7Var2.e);
                bundle8.putInt("semanticAction", lq7Var2.f);
                bundle7.putBundle(num, bundle8);
                i10 = i3 + 1;
                arrayList5 = arrayList;
                str = str4;
            }
            bundle5.putBundle("invisible_actions", bundle7);
            bundle6.putBundle("invisible_actions", bundle7);
            Bundle bundle12 = wq7Var.v;
            Bundle bundle13 = bundle12;
            if (bundle12 == null) {
                Bundle bundle14 = new Bundle();
                wq7Var.v = bundle14;
                bundle13 = bundle14;
            }
            bundle13.putBundle("android.car.EXTENSIONS", bundle5);
            ((Bundle) this.e).putBundle("android.car.EXTENSIONS", bundle6);
        }
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 24) {
            ((Notification.Builder) this.c).setExtras(wq7Var.v);
            dj0.x((Notification.Builder) this.c);
        }
        if (i13 >= 26) {
            zr5.h((Notification.Builder) this.c);
            zr5.j((Notification.Builder) this.c);
            zr5.k((Notification.Builder) this.c, wq7Var.z);
            zr5.l((Notification.Builder) this.c, wq7Var.B);
            zr5.i((Notification.Builder) this.c, wq7Var.C ? 1 : 0);
            if (!TextUtils.isEmpty(wq7Var.y)) {
                bubbleMetadata = null;
                i = 0;
                ((Notification.Builder) this.c).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
                if (i13 >= 28) {
                    int size4 = arrayList4.size();
                    int i14 = i;
                    while (i14 < size4) {
                        Object obj4 = arrayList4.get(i14);
                        i14++;
                        t98 t98Var2 = (t98) obj4;
                        Notification.Builder builder3 = (Notification.Builder) this.c;
                        t98Var2.getClass();
                        up.a(builder3, up.I(t98Var2));
                    }
                }
                i2 = Build.VERSION.SDK_INT;
                if (i2 >= 29) {
                    return;
                }
                re.x((Notification.Builder) this.c, wq7Var.D);
                Notification.Builder builder4 = (Notification.Builder) this.c;
                uq7 uq7Var = wq7Var.E;
                if (uq7Var != null) {
                    if (i2 >= 30) {
                        bubbleMetadata2 = tq7.a(uq7Var);
                    } else if (i2 == 29) {
                        bubbleMetadata2 = sq7.a(uq7Var);
                    }
                    re.z(builder4, bubbleMetadata2);
                    uf6Var = wq7Var.A;
                    if (uf6Var == null) {
                        re.E((Notification.Builder) this.c, uf6Var.b);
                        return;
                    }
                    return;
                }
                bubbleMetadata2 = bubbleMetadata;
                re.z(builder4, bubbleMetadata2);
                uf6Var = wq7Var.A;
                if (uf6Var == null) {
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

    @Override // o37
    public final boolean a() {
        return true;
    }

    @Override // o37
    public final void b(bka bkaVar, t7 t7Var) {
        this.a = bkaVar != null;
    }

    @Override // o37
    public final boolean c(t7 t7Var, RectF rectF) {
        LinearLayout linearLayout = (LinearLayout) this.b;
        rectF.set(0.0f, 0.0f, linearLayout.getWidth(), linearLayout.getHeight());
        return true;
    }

    @Override // o37
    public final boolean d() {
        return false;
    }

    @Override // zog
    public final ArrayList e(tr5 tr5Var) {
        Bitmap createBitmap;
        if (((i0h) this.e) == null) {
            zzb();
        }
        if (((i0h) this.e) == null) {
            throw new jh7("Waiting for the image labeling module to be downloaded. Please wait.", 14);
        }
        Bitmap bitmap = tr5Var.a;
        c7i.h(bitmap);
        int i = tr5Var.d;
        int i2 = tr5Var.b;
        int i3 = tr5Var.c;
        if (i == 0) {
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3);
        } else {
            Matrix matrix = new Matrix();
            matrix.postRotate(i);
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3, matrix, true);
        }
        try {
            i0h i0hVar = (i0h) this.e;
            c7i.h(i0hVar);
            xt7 xt7Var = new xt7(createBitmap);
            Parcel R = i0hVar.R();
            int i4 = dug.a;
            R.writeStrongBinder(xt7Var);
            R.writeInt(1);
            int r = c9i.r(R, 20293);
            c9i.q(R, 2, 4);
            R.writeInt(-1);
            c9i.s(R, r);
            Parcel T = i0hVar.T(R, 1);
            fph[] fphVarArr = (fph[]) T.createTypedArray(fph.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            for (fph fphVar : fphVarArr) {
                arrayList.add(new vn5(fphVar.c, fphVar.d, fphVar.b, fphVar.a));
            }
            return arrayList;
        } catch (RemoteException e) {
            throw new jh7("Failed to run legacy image labeler.", e);
        }
    }

    @Override // o37
    public final boolean f() {
        return false;
    }

    @Override // o37
    public final boolean g(t7 t7Var) {
        return false;
    }

    @Override // o37
    public final int getButtonsGlassBackgroundColor() {
        en0 en0Var = (en0) ((by4) this.d).b;
        return en0Var.a(en0Var.e);
    }

    @Override // o37
    public final rm0 getButtonsGlassColorProvider() {
        return (by4) this.d;
    }

    @Override // o37
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // o37
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // o37
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // o37
    public final rm0 getMenuGlassColorProvider() {
        return (by4) this.d;
    }

    @Override // o37
    public final View getMenuHostView() {
        return (LinearLayout) this.b;
    }

    @Override // o37
    public final int getMenuLiftedClipTop() {
        return 0;
    }

    @Override // o37
    public final View getMenuLiftedView() {
        return null;
    }

    @Override // o37
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // o37
    public final ave getMenuResourcesProvider() {
        return ((cy4) this.e).d;
    }

    @Override // o37
    public final int getMenuRise() {
        return 0;
    }

    @Override // o37
    public final int getMenuShiftX() {
        return 0;
    }

    @Override // o37
    public final int getMenuShiftY() {
        return 0;
    }

    @Override // o37
    public final View getMenuView() {
        return null;
    }

    @Override // o37
    public final bka getOpenMenuOverlay() {
        if (this.a) {
            return (bka) this.c;
        }
        return null;
    }

    @Override // o37
    public final boolean h() {
        return true;
    }

    @Override // o37
    public final boolean i() {
        return true;
    }

    @Override // o37
    public final /* synthetic */ float j(RectF rectF) {
        tm6.b(this, rectF);
        return 0.0f;
    }

    @Override // o37
    public final boolean k() {
        return false;
    }

    @Override // o37
    public final boolean l(t7 t7Var) {
        return true;
    }

    @Override // o37
    public final zm0 m(bka bkaVar) {
        zm0 c = ((cy4) this.e).c.e.c(bkaVar, null, false);
        c.q((by4) this.d);
        qm8.s(c, pm.M(14.0f), 6.0f);
        return c;
    }

    @Override // o37
    public final boolean n() {
        return false;
    }

    @Override // o37
    public final void setMenuGlassFrostedProgress(float f2) {
        l25 l25Var = ((cy4) this.e).c.f;
        if (l25Var != null) {
            l25Var.l(f2);
        }
        ((by4) this.d).a = f2;
    }

    @Override // zog
    public final void zzb() {
        djh m6hVar;
        String str = (String) this.d;
        Context context = (Context) this.b;
        Log.d("LegacyLabelDelegate", "Try to load legacy label module.");
        if (((i0h) this.e) == null) {
            try {
                IBinder b = lt3.c(context, lt3.b, str).b("com.google.android.gms.vision.label.ChimeraNativeImageLabelerCreator");
                int i = tbh.b;
                if (b == null) {
                    m6hVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator");
                    m6hVar = queryLocalInterface instanceof djh ? (djh) queryLocalInterface : new m6h(b, "com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator", (byte) 7);
                }
                i0h Z = ((m6h) m6hVar).Z(new xt7(context), (szh) this.c);
                this.e = Z;
                if (Z != null || this.a) {
                    return;
                }
                Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                lx7.a(context);
                this.a = true;
            } catch (RemoteException e) {
                throw new jh7("Failed to create legacy image labeler.", e);
            } catch (it3 e2) {
                if (str.equals("com.google.android.gms.vision.dynamite")) {
                    throw new jh7("Failed to load deprecated vision dynamite module.", e2);
                }
                if (this.a) {
                    return;
                }
                Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                lx7.a(context);
                this.a = true;
            }
        }
    }

    @Override // zog
    public final void zzc() {
        i0h i0hVar = (i0h) this.e;
        if (i0hVar != null) {
            try {
                i0hVar.V(i0hVar.R(), 2);
            } catch (RemoteException e) {
                Log.e("LegacyLabelDelegate", "Failed to release legacy image labeler.", e);
            }
            this.e = null;
        }
    }

    public q41(Context context, yn5 yn5Var) {
        this.b = context;
        Locale.getDefault().getLanguage().equals(Locale.ENGLISH.getLanguage());
        this.c = new szh(1, -1, yn5Var.a, 1);
        f35.b.getClass();
        this.d = y35.a(context) >= 200400000 ? "com.google.android.gms.vision.ica" : "com.google.android.gms.vision.dynamite";
    }

    public q41(e84 e84Var, wo4 wo4Var, c0f c0fVar, cri criVar, boolean z) {
        this.b = e84Var;
        this.c = wo4Var;
        this.d = c0fVar;
        this.e = criVar;
        this.a = z;
    }

    public q41(cy4 cy4Var, LinearLayout linearLayout, bka bkaVar) {
        this.e = cy4Var;
        this.d = new by4(n3h.m(cy4Var.d));
        this.b = linearLayout;
        this.c = bkaVar;
    }
}
