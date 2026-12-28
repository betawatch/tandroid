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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class h51 implements s87, vdg {
    public static final o31 f = new o31();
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
    public h51(lw7 lw7Var) {
        Notification.Builder builder;
        String str;
        int i;
        Notification.BubbleMetadata bubbleMetadata;
        int i2;
        Notification.BubbleMetadata bubbleMetadata2;
        vk6 vk6Var;
        Bundle[] bundleArr;
        ArrayList arrayList;
        int i3;
        ArrayList arrayList2;
        this.e = new Bundle();
        this.d = lw7Var;
        Context context = lw7Var.a;
        ArrayList arrayList3 = lw7Var.G;
        ArrayList arrayList4 = lw7Var.c;
        ArrayList arrayList5 = lw7Var.d;
        this.b = context;
        if (Build.VERSION.SDK_INT >= 26) {
            builder = hx5.a(context, lw7Var.y);
            this.c = builder;
        } else {
            builder = new Notification.Builder(context);
            this.c = builder;
        }
        Notification notification = lw7Var.F;
        Context context2 = null;
        builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(lw7Var.e).setContentText(lw7Var.f).setContentInfo(null).setContentIntent(lw7Var.g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(lw7Var.i).setProgress(lw7Var.n, lw7Var.o, lw7Var.p);
        IconCompat iconCompat = lw7Var.h;
        builder.setLargeIcon(iconCompat == null ? null : wnh.a(iconCompat, context));
        builder.setSubText(lw7Var.m).setUsesChronometer(false).setPriority(lw7Var.j);
        ArrayList arrayList6 = lw7Var.b;
        int size = arrayList6.size();
        int i4 = 0;
        while (true) {
            str = "android.support.allowGeneratedReplies";
            if (i4 >= size) {
                break;
            }
            Object obj = arrayList6.get(i4);
            i4++;
            aw7 aw7Var = (aw7) obj;
            IconCompat a = aw7Var.a();
            byte b = aw7Var.f;
            boolean z = aw7Var.d;
            Bundle bundle = aw7Var.a;
            ArrayList arrayList7 = arrayList6;
            int i5 = size;
            Notification.Action.Builder builder2 = new Notification.Action.Builder(a != null ? wnh.a(a, context2) : context2, aw7Var.h, aw7Var.i);
            yh9[] yh9VarArr = aw7Var.c;
            if (yh9VarArr != null) {
                RemoteInput[] a2 = yh9.a(yh9VarArr);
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
            bundle2.putBoolean("android.support.action.showsUserInterface", aw7Var.e);
            builder2.addExtras(bundle2);
            ((Notification.Builder) this.c).addAction(builder2.build());
            arrayList6 = arrayList7;
            size = i5;
            context2 = null;
        }
        Bundle bundle3 = lw7Var.v;
        if (bundle3 != null) {
            ((Bundle) this.e).putAll(bundle3);
        }
        ((Notification.Builder) this.c).setShowWhen(lw7Var.k);
        ((Notification.Builder) this.c).setLocalOnly(lw7Var.t);
        ((Notification.Builder) this.c).setGroup(lw7Var.q);
        ((Notification.Builder) this.c).setSortKey(lw7Var.s);
        ((Notification.Builder) this.c).setGroupSummary(lw7Var.r);
        this.a = lw7Var.C;
        ((Notification.Builder) this.c).setCategory(lw7Var.u);
        ((Notification.Builder) this.c).setColor(lw7Var.w);
        ((Notification.Builder) this.c).setVisibility(lw7Var.x);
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
                    of8 of8Var = (of8) obj2;
                    CharSequence charSequence = of8Var.a;
                    String str2 = of8Var.c;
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
            Bundle bundle4 = lw7Var.v;
            if (bundle4 == null) {
                bundle4 = new Bundle();
                lw7Var.v = bundle4;
            }
            Bundle bundle5 = bundle4.getBundle("android.car.EXTENSIONS");
            bundle5 = bundle5 == null ? new Bundle() : bundle5;
            Bundle bundle6 = new Bundle(bundle5);
            Bundle bundle7 = new Bundle();
            int i10 = 0;
            while (i10 < arrayList5.size()) {
                String num = Integer.toString(i10);
                aw7 aw7Var2 = (aw7) arrayList5.get(i10);
                Bundle bundle8 = new Bundle();
                IconCompat a3 = aw7Var2.a();
                Bundle bundle9 = aw7Var2.a;
                bundle8.putInt("icon", a3 != null ? a3.g() : 0);
                bundle8.putCharSequence("title", aw7Var2.h);
                bundle8.putParcelable("actionIntent", aw7Var2.i);
                Bundle bundle10 = new Bundle(bundle9);
                bundle10.putBoolean(str, aw7Var2.d);
                bundle8.putBundle("extras", bundle10);
                yh9[] yh9VarArr2 = aw7Var2.c;
                if (yh9VarArr2 == null) {
                    arrayList = arrayList5;
                    i3 = i10;
                    bundleArr = null;
                } else {
                    bundleArr = new Bundle[yh9VarArr2.length];
                    arrayList = arrayList5;
                    i3 = i10;
                    int i11 = 0;
                    while (i11 < yh9VarArr2.length) {
                        yh9 yh9Var = yh9VarArr2[i11];
                        int i12 = i11;
                        Bundle bundle11 = new Bundle();
                        yh9Var.getClass();
                        yh9[] yh9VarArr3 = yh9VarArr2;
                        String str3 = str;
                        bundle11.putString("resultKey", "extra_voice_reply");
                        bundle11.putCharSequence("label", yh9Var.a);
                        bundle11.putCharSequenceArray("choices", null);
                        bundle11.putBoolean("allowFreeFormInput", true);
                        bundle11.putBundle("extras", yh9Var.b);
                        HashSet hashSet = yh9Var.c;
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
                        yh9VarArr2 = yh9VarArr3;
                        str = str3;
                    }
                }
                String str4 = str;
                bundle8.putParcelableArray("remoteInputs", bundleArr);
                bundle8.putBoolean("showsUserInterface", aw7Var2.e);
                bundle8.putInt("semanticAction", aw7Var2.f);
                bundle7.putBundle(num, bundle8);
                i10 = i3 + 1;
                arrayList5 = arrayList;
                str = str4;
            }
            bundle5.putBundle("invisible_actions", bundle7);
            bundle6.putBundle("invisible_actions", bundle7);
            Bundle bundle12 = lw7Var.v;
            Bundle bundle13 = bundle12;
            if (bundle12 == null) {
                Bundle bundle14 = new Bundle();
                lw7Var.v = bundle14;
                bundle13 = bundle14;
            }
            bundle13.putBundle("android.car.EXTENSIONS", bundle5);
            ((Bundle) this.e).putBundle("android.car.EXTENSIONS", bundle6);
        }
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 24) {
            ((Notification.Builder) this.c).setExtras(lw7Var.v);
            kj0.o((Notification.Builder) this.c);
        }
        if (i13 >= 26) {
            hx5.h((Notification.Builder) this.c);
            hx5.j((Notification.Builder) this.c);
            hx5.k((Notification.Builder) this.c, lw7Var.z);
            hx5.l((Notification.Builder) this.c, lw7Var.B);
            hx5.i((Notification.Builder) this.c, lw7Var.C ? 1 : 0);
            if (!TextUtils.isEmpty(lw7Var.y)) {
                bubbleMetadata = null;
                i = 0;
                ((Notification.Builder) this.c).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
                if (i13 >= 28) {
                    int size4 = arrayList4.size();
                    int i14 = i;
                    while (i14 < size4) {
                        Object obj4 = arrayList4.get(i14);
                        i14++;
                        of8 of8Var2 = (of8) obj4;
                        Notification.Builder builder3 = (Notification.Builder) this.c;
                        of8Var2.getClass();
                        sp.a(builder3, sp.G(of8Var2));
                    }
                }
                i2 = Build.VERSION.SDK_INT;
                if (i2 >= 29) {
                    return;
                }
                pe.x((Notification.Builder) this.c, lw7Var.D);
                Notification.Builder builder4 = (Notification.Builder) this.c;
                jw7 jw7Var = lw7Var.E;
                if (jw7Var != null) {
                    if (i2 >= 30) {
                        bubbleMetadata2 = iw7.a(jw7Var);
                    } else if (i2 == 29) {
                        bubbleMetadata2 = hw7.a(jw7Var);
                    }
                    pe.z(builder4, bubbleMetadata2);
                    vk6Var = lw7Var.A;
                    if (vk6Var == null) {
                        pe.E((Notification.Builder) this.c, vk6Var.b);
                        return;
                    }
                    return;
                }
                bubbleMetadata2 = bubbleMetadata;
                pe.z(builder4, bubbleMetadata2);
                vk6Var = lw7Var.A;
                if (vk6Var == null) {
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

    @Override // s87
    public final boolean a() {
        return true;
    }

    @Override // s87
    public final void b(vta vtaVar, r7 r7Var) {
        this.a = vtaVar != null;
    }

    @Override // s87
    public final boolean c(r7 r7Var, RectF rectF) {
        LinearLayout linearLayout = (LinearLayout) this.b;
        rectF.set(0.0f, 0.0f, linearLayout.getWidth(), linearLayout.getHeight());
        return true;
    }

    @Override // s87
    public final boolean d() {
        return false;
    }

    @Override // vdg
    public final ArrayList e(zw5 zw5Var) {
        Bitmap createBitmap;
        if (((hpg) this.e) == null) {
            zzb();
        }
        if (((hpg) this.e) == null) {
            throw new zm7("Waiting for the image labeling module to be downloaded. Please wait.", 14);
        }
        Bitmap bitmap = zw5Var.a;
        dvh.h(bitmap);
        int i = zw5Var.d;
        int i2 = zw5Var.b;
        int i3 = zw5Var.c;
        if (i == 0) {
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3);
        } else {
            Matrix matrix = new Matrix();
            matrix.postRotate(i);
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3, matrix, true);
        }
        try {
            hpg hpgVar = (hpg) this.e;
            dvh.h(hpgVar);
            oz7 oz7Var = new oz7(createBitmap);
            Parcel R = hpgVar.R();
            int i4 = bjg.a;
            R.writeStrongBinder(oz7Var);
            R.writeInt(1);
            int r = wwh.r(R, 20293);
            wwh.q(R, 2, 4);
            R.writeInt(-1);
            wwh.s(R, r);
            Parcel T = hpgVar.T(R, 1);
            eeh[] eehVarArr = (eeh[]) T.createTypedArray(eeh.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            for (eeh eehVar : eehVarArr) {
                arrayList.add(new ys5(eehVar.c, eehVar.d, eehVar.b, eehVar.a));
            }
            return arrayList;
        } catch (RemoteException e) {
            throw new zm7("Failed to run legacy image labeler.", e);
        }
    }

    @Override // s87
    public final boolean f() {
        return false;
    }

    @Override // s87
    public final boolean g(r7 r7Var) {
        return false;
    }

    @Override // s87
    public final int getButtonsGlassBackgroundColor() {
        nn0 nn0Var = (nn0) ((l25) this.d).b;
        return nn0Var.a(nn0Var.e);
    }

    @Override // s87
    public final an0 getButtonsGlassColorProvider() {
        return (l25) this.d;
    }

    @Override // s87
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // s87
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // s87
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // s87
    public final an0 getMenuGlassColorProvider() {
        return (l25) this.d;
    }

    @Override // s87
    public final View getMenuHostView() {
        return (LinearLayout) this.b;
    }

    @Override // s87
    public final int getMenuLiftedClipTop() {
        return 0;
    }

    @Override // s87
    public final View getMenuLiftedView() {
        return null;
    }

    @Override // s87
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // s87
    public final wie getMenuResourcesProvider() {
        return ((m25) this.e).d;
    }

    @Override // s87
    public final int getMenuRise() {
        return 0;
    }

    @Override // s87
    public final int getMenuShiftX() {
        return 0;
    }

    @Override // s87
    public final int getMenuShiftY() {
        return 0;
    }

    @Override // s87
    public final View getMenuView() {
        return null;
    }

    @Override // s87
    public final vta getOpenMenuOverlay() {
        if (this.a) {
            return (vta) this.c;
        }
        return null;
    }

    @Override // s87
    public final boolean h() {
        return true;
    }

    @Override // s87
    public final boolean i() {
        return true;
    }

    @Override // s87
    public final /* synthetic */ float j(RectF rectF) {
        ss6.a(this, rectF);
        return 0.0f;
    }

    @Override // s87
    public final boolean k() {
        return false;
    }

    @Override // s87
    public final boolean l(r7 r7Var) {
        return true;
    }

    @Override // s87
    public final in0 m(vta vtaVar) {
        in0 c = ((m25) this.e).c.e.c(vtaVar, null, false);
        c.q((l25) this.d);
        vs8.s(c, nm.M(14.0f), 6.0f);
        return c;
    }

    @Override // s87
    public final boolean n() {
        return false;
    }

    @Override // s87
    public final void setMenuGlassFrostedProgress(float f2) {
        a75 a75Var = ((m25) this.e).c.f;
        if (a75Var != null) {
            a75Var.k(f2);
        }
        ((l25) this.d).a = f2;
    }

    @Override // vdg
    public final void zzb() {
        c8h kvgVar;
        String str = (String) this.d;
        Context context = (Context) this.b;
        Log.d("LegacyLabelDelegate", "Try to load legacy label module.");
        if (((hpg) this.e) == null) {
            try {
                IBinder b = kw3.c(context, kw3.b, str).b("com.google.android.gms.vision.label.ChimeraNativeImageLabelerCreator");
                int i = s0h.b;
                if (b == null) {
                    kvgVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator");
                    kvgVar = queryLocalInterface instanceof c8h ? (c8h) queryLocalInterface : new kvg(b, "com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator", (byte) 7);
                }
                hpg Z = ((kvg) kvgVar).Z(new oz7(context), (roh) this.c);
                this.e = Z;
                if (Z != null || this.a) {
                    return;
                }
                Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                u28.a(context);
                this.a = true;
            } catch (RemoteException e) {
                throw new zm7("Failed to create legacy image labeler.", e);
            } catch (hw3 e2) {
                if (str.equals("com.google.android.gms.vision.dynamite")) {
                    throw new zm7("Failed to load deprecated vision dynamite module.", e2);
                }
                if (this.a) {
                    return;
                }
                Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                u28.a(context);
                this.a = true;
            }
        }
    }

    @Override // vdg
    public final void zzc() {
        hpg hpgVar = (hpg) this.e;
        if (hpgVar != null) {
            try {
                hpgVar.V(hpgVar.R(), 2);
            } catch (RemoteException e) {
                Log.e("LegacyLabelDelegate", "Failed to release legacy image labeler.", e);
            }
            this.e = null;
        }
    }

    public h51(Context context, bt5 bt5Var) {
        this.b = context;
        Locale.getDefault().getLanguage().equals(Locale.ENGLISH.getLanguage());
        this.c = new roh(1, -1, bt5Var.a, 1);
        v75.b.getClass();
        this.d = o85.a(context) >= 200400000 ? "com.google.android.gms.vision.ica" : "com.google.android.gms.vision.dynamite";
    }

    public h51(wb4 wb4Var, dt4 dt4Var, aoe aoeVar, egi egiVar, boolean z) {
        this.b = wb4Var;
        this.c = dt4Var;
        this.d = aoeVar;
        this.e = egiVar;
        this.a = z;
    }

    public h51(m25 m25Var, LinearLayout linearLayout, vta vtaVar) {
        this.e = m25Var;
        this.d = new l25(ksg.m(m25Var.d));
        this.b = linearLayout;
        this.c = vtaVar;
    }
}
