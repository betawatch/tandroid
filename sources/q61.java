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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class q61 implements zf7, g4e {
    public static final w41 f = new w41();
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
    public q61(w38 w38Var) {
        Notification.Builder builder;
        String str;
        int i;
        Notification.BubbleMetadata bubbleMetadata;
        int i2;
        Notification.BubbleMetadata bubbleMetadata2;
        jr6 jr6Var;
        Bundle[] bundleArr;
        ArrayList arrayList;
        int i3;
        ArrayList arrayList2;
        this.e = new Bundle();
        this.d = w38Var;
        Context context = w38Var.a;
        ArrayList arrayList3 = w38Var.G;
        ArrayList arrayList4 = w38Var.c;
        ArrayList arrayList5 = w38Var.d;
        this.b = context;
        if (Build.VERSION.SDK_INT >= 26) {
            builder = f36.a(context, w38Var.y);
            this.c = builder;
        } else {
            builder = new Notification.Builder(context);
            this.c = builder;
        }
        Notification notification = w38Var.F;
        Context context2 = null;
        builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(w38Var.e).setContentText(w38Var.f).setContentInfo(null).setContentIntent(w38Var.g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(w38Var.i).setProgress(w38Var.n, w38Var.o, w38Var.p);
        IconCompat iconCompat = w38Var.h;
        builder.setLargeIcon(iconCompat == null ? null : xdf.a(iconCompat, context));
        builder.setSubText(w38Var.m).setUsesChronometer(false).setPriority(w38Var.j);
        ArrayList arrayList6 = w38Var.b;
        int size = arrayList6.size();
        int i4 = 0;
        while (true) {
            str = "android.support.allowGeneratedReplies";
            if (i4 >= size) {
                break;
            }
            Object obj = arrayList6.get(i4);
            i4++;
            l38 l38Var = (l38) obj;
            IconCompat a = l38Var.a();
            byte b = l38Var.f;
            boolean z = l38Var.d;
            Bundle bundle = l38Var.a;
            ArrayList arrayList7 = arrayList6;
            int i5 = size;
            Notification.Action.Builder builder2 = new Notification.Action.Builder(a != null ? xdf.a(a, context2) : context2, l38Var.h, l38Var.i);
            jr9[] jr9VarArr = l38Var.c;
            if (jr9VarArr != null) {
                RemoteInput[] a2 = jr9.a(jr9VarArr);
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
                gk0.m(builder2, z);
            }
            bundle2.putInt("android.support.action.semanticAction", b);
            if (i7 >= 28) {
                hq.A(builder2, b);
            }
            if (i7 >= 29) {
                ue.A(builder2);
            }
            if (i7 >= 31) {
                m00.v(builder2);
            }
            bundle2.putBoolean("android.support.action.showsUserInterface", l38Var.e);
            builder2.addExtras(bundle2);
            ((Notification.Builder) this.c).addAction(builder2.build());
            arrayList6 = arrayList7;
            size = i5;
            context2 = null;
        }
        Bundle bundle3 = w38Var.v;
        if (bundle3 != null) {
            ((Bundle) this.e).putAll(bundle3);
        }
        ((Notification.Builder) this.c).setShowWhen(w38Var.k);
        ((Notification.Builder) this.c).setLocalOnly(w38Var.t);
        ((Notification.Builder) this.c).setGroup(w38Var.q);
        ((Notification.Builder) this.c).setSortKey(w38Var.s);
        ((Notification.Builder) this.c).setGroupSummary(w38Var.r);
        this.a = w38Var.C;
        ((Notification.Builder) this.c).setCategory(w38Var.u);
        ((Notification.Builder) this.c).setColor(w38Var.w);
        ((Notification.Builder) this.c).setVisibility(w38Var.x);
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
                    wn8 wn8Var = (wn8) obj2;
                    CharSequence charSequence = wn8Var.a;
                    String str2 = wn8Var.c;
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
                    tu tuVar = new tu(arrayList3.size() + arrayList2.size());
                    tuVar.addAll(arrayList2);
                    tuVar.addAll(arrayList3);
                    arrayList3 = new ArrayList(tuVar);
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
            Bundle bundle4 = w38Var.v;
            if (bundle4 == null) {
                bundle4 = new Bundle();
                w38Var.v = bundle4;
            }
            Bundle bundle5 = bundle4.getBundle("android.car.EXTENSIONS");
            bundle5 = bundle5 == null ? new Bundle() : bundle5;
            Bundle bundle6 = new Bundle(bundle5);
            Bundle bundle7 = new Bundle();
            int i10 = 0;
            while (i10 < arrayList5.size()) {
                String num = Integer.toString(i10);
                l38 l38Var2 = (l38) arrayList5.get(i10);
                Bundle bundle8 = new Bundle();
                IconCompat a3 = l38Var2.a();
                Bundle bundle9 = l38Var2.a;
                bundle8.putInt("icon", a3 != null ? a3.g() : 0);
                bundle8.putCharSequence("title", l38Var2.h);
                bundle8.putParcelable("actionIntent", l38Var2.i);
                Bundle bundle10 = new Bundle(bundle9);
                bundle10.putBoolean(str, l38Var2.d);
                bundle8.putBundle("extras", bundle10);
                jr9[] jr9VarArr2 = l38Var2.c;
                if (jr9VarArr2 == null) {
                    arrayList = arrayList5;
                    i3 = i10;
                    bundleArr = null;
                } else {
                    bundleArr = new Bundle[jr9VarArr2.length];
                    arrayList = arrayList5;
                    i3 = i10;
                    int i11 = 0;
                    while (i11 < jr9VarArr2.length) {
                        jr9 jr9Var = jr9VarArr2[i11];
                        int i12 = i11;
                        Bundle bundle11 = new Bundle();
                        jr9Var.getClass();
                        jr9[] jr9VarArr3 = jr9VarArr2;
                        String str3 = str;
                        bundle11.putString("resultKey", "extra_voice_reply");
                        bundle11.putCharSequence("label", jr9Var.a);
                        bundle11.putCharSequenceArray("choices", null);
                        bundle11.putBoolean("allowFreeFormInput", true);
                        bundle11.putBundle("extras", jr9Var.b);
                        HashSet hashSet = jr9Var.c;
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
                        jr9VarArr2 = jr9VarArr3;
                        str = str3;
                    }
                }
                String str4 = str;
                bundle8.putParcelableArray("remoteInputs", bundleArr);
                bundle8.putBoolean("showsUserInterface", l38Var2.e);
                bundle8.putInt("semanticAction", l38Var2.f);
                bundle7.putBundle(num, bundle8);
                i10 = i3 + 1;
                arrayList5 = arrayList;
                str = str4;
            }
            bundle5.putBundle("invisible_actions", bundle7);
            bundle6.putBundle("invisible_actions", bundle7);
            Bundle bundle12 = w38Var.v;
            Bundle bundle13 = bundle12;
            if (bundle12 == null) {
                Bundle bundle14 = new Bundle();
                w38Var.v = bundle14;
                bundle13 = bundle14;
            }
            bundle13.putBundle("android.car.EXTENSIONS", bundle5);
            ((Bundle) this.e).putBundle("android.car.EXTENSIONS", bundle6);
        }
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 24) {
            ((Notification.Builder) this.c).setExtras(w38Var.v);
            gk0.n((Notification.Builder) this.c);
        }
        if (i13 >= 26) {
            f36.h((Notification.Builder) this.c);
            f36.j((Notification.Builder) this.c);
            f36.k((Notification.Builder) this.c, w38Var.z);
            f36.l((Notification.Builder) this.c, w38Var.B);
            f36.i((Notification.Builder) this.c, w38Var.C ? 1 : 0);
            if (!TextUtils.isEmpty(w38Var.y)) {
                bubbleMetadata = null;
                i = 0;
                ((Notification.Builder) this.c).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
                if (i13 >= 28) {
                    int size4 = arrayList4.size();
                    int i14 = i;
                    while (i14 < size4) {
                        Object obj4 = arrayList4.get(i14);
                        i14++;
                        wn8 wn8Var2 = (wn8) obj4;
                        Notification.Builder builder3 = (Notification.Builder) this.c;
                        wn8Var2.getClass();
                        hq.a(builder3, hq.G(wn8Var2));
                    }
                }
                i2 = Build.VERSION.SDK_INT;
                if (i2 >= 29) {
                    return;
                }
                ue.x((Notification.Builder) this.c, w38Var.D);
                Notification.Builder builder4 = (Notification.Builder) this.c;
                u38 u38Var = w38Var.E;
                if (u38Var != null) {
                    if (i2 >= 30) {
                        bubbleMetadata2 = t38.a(u38Var);
                    } else if (i2 == 29) {
                        bubbleMetadata2 = s38.a(u38Var);
                    }
                    ue.z(builder4, bubbleMetadata2);
                    jr6Var = w38Var.A;
                    if (jr6Var == null) {
                        ue.E((Notification.Builder) this.c, jr6Var.b);
                        return;
                    }
                    return;
                }
                bubbleMetadata2 = bubbleMetadata;
                ue.z(builder4, bubbleMetadata2);
                jr6Var = w38Var.A;
                if (jr6Var == null) {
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

    public static void n(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -4;
    }

    @Override // zf7
    public final boolean a() {
        return true;
    }

    @Override // zf7
    public final void b(e5b e5bVar, t7 t7Var) {
        this.a = e5bVar != null;
    }

    @Override // zf7
    public final boolean c(t7 t7Var, RectF rectF) {
        LinearLayout linearLayout = (LinearLayout) this.b;
        rectF.set(0.0f, 0.0f, linearLayout.getWidth(), linearLayout.getHeight());
        return true;
    }

    @Override // zf7
    public final boolean d() {
        return false;
    }

    @Override // g4e
    public final ArrayList e(x26 x26Var) {
        Bitmap createBitmap;
        if (((ufe) this.e) == null) {
            zzb();
        }
        if (((ufe) this.e) == null) {
            throw new gu7("Waiting for the image labeling module to be downloaded. Please wait.", 14);
        }
        Bitmap bitmap = x26Var.a;
        zkf.h(bitmap);
        int i = x26Var.d;
        int i2 = x26Var.b;
        int i3 = x26Var.c;
        if (i == 0) {
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3);
        } else {
            Matrix matrix = new Matrix();
            matrix.postRotate(i);
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3, matrix, true);
        }
        try {
            ufe ufeVar = (ufe) this.e;
            zkf.h(ufeVar);
            a78 a78Var = new a78(createBitmap);
            Parcel R = ufeVar.R();
            int i4 = m9e.a;
            R.writeStrongBinder(a78Var);
            R.writeInt(1);
            int r = umf.r(R, 20293);
            umf.q(R, 2, 4);
            R.writeInt(-1);
            umf.s(R, r);
            Parcel T = ufeVar.T(R, 1);
            r4f[] r4fVarArr = (r4f[]) T.createTypedArray(r4f.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            for (r4f r4fVar : r4fVarArr) {
                arrayList.add(new wy5(r4fVar.c, r4fVar.d, r4fVar.b, r4fVar.a));
            }
            return arrayList;
        } catch (RemoteException e) {
            throw new gu7("Failed to run legacy image labeler.", e);
        }
    }

    @Override // zf7
    public final boolean f() {
        return false;
    }

    @Override // zf7
    public final boolean g(t7 t7Var) {
        return false;
    }

    @Override // zf7
    public final int getButtonsGlassBackgroundColor() {
        no0 no0Var = (no0) ((s65) this.d).b;
        return no0Var.a(no0Var.e);
    }

    @Override // zf7
    public final ao0 getButtonsGlassColorProvider() {
        return (s65) this.d;
    }

    @Override // zf7
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override // zf7
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override // zf7
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override // zf7
    public final ao0 getMenuGlassColorProvider() {
        return (s65) this.d;
    }

    @Override // zf7
    public final View getMenuHostView() {
        return (LinearLayout) this.b;
    }

    @Override // zf7
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override // zf7
    public final h8c getMenuResourcesProvider() {
        return ((t65) this.e).d;
    }

    @Override // zf7
    public final int getMenuRise() {
        return 0;
    }

    @Override // zf7
    public final int getMenuShiftX() {
        return 0;
    }

    @Override // zf7
    public final int getMenuShiftY() {
        return 0;
    }

    @Override // zf7
    public final View getMenuView() {
        return null;
    }

    @Override // zf7
    public final e5b getOpenMenuOverlay() {
        if (this.a) {
            return (e5b) this.c;
        }
        return null;
    }

    @Override // zf7
    public final boolean h() {
        return true;
    }

    @Override // zf7
    public final boolean i() {
        return true;
    }

    @Override // zf7
    public final boolean j() {
        return false;
    }

    @Override // zf7
    public final boolean k(t7 t7Var) {
        return true;
    }

    @Override // zf7
    public final io0 l(e5b e5bVar) {
        io0 c = ((t65) this.e).c.e.c(e5bVar, null, false);
        c.q((s65) this.d);
        j19.s(c, cn.M(14.0f), 6.0f);
        return c;
    }

    @Override // zf7
    public final boolean m() {
        return false;
    }

    @Override // zf7
    public final void setMenuGlassFrostedProgress(float f2) {
        ib5 ib5Var = ((t65) this.e).c.f;
        if (ib5Var != null) {
            ib5Var.l(f2);
        }
        ((s65) this.d).a = f2;
    }

    @Override // g4e
    public final void zzb() {
        oye xleVar;
        String str = (String) this.d;
        Context context = (Context) this.b;
        Log.d("LegacyLabelDelegate", "Try to load legacy label module.");
        if (((ufe) this.e) == null) {
            try {
                IBinder b = rz3.c(context, rz3.b, str).b("com.google.android.gms.vision.label.ChimeraNativeImageLabelerCreator");
                int i = ere.b;
                if (b == null) {
                    xleVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator");
                    xleVar = queryLocalInterface instanceof oye ? (oye) queryLocalInterface : new xle(b, "com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator", (byte) 7);
                }
                ufe Z = ((xle) xleVar).Z(new a78(context), (eff) this.c);
                this.e = Z;
                if (Z != null || this.a) {
                    return;
                }
                Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                pa8.a(context);
                this.a = true;
            } catch (RemoteException e) {
                throw new gu7("Failed to create legacy image labeler.", e);
            } catch (oz3 e2) {
                if (str.equals("com.google.android.gms.vision.dynamite")) {
                    throw new gu7("Failed to load deprecated vision dynamite module.", e2);
                }
                if (this.a) {
                    return;
                }
                Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                pa8.a(context);
                this.a = true;
            }
        }
    }

    @Override // g4e
    public final void zzc() {
        ufe ufeVar = (ufe) this.e;
        if (ufeVar != null) {
            try {
                ufeVar.V(ufeVar.R(), 2);
            } catch (RemoteException e) {
                Log.e("LegacyLabelDelegate", "Failed to release legacy image labeler.", e);
            }
            this.e = null;
        }
    }

    public q61(Context context, zy5 zy5Var) {
        this.b = context;
        Locale.getDefault().getLanguage().equals(Locale.ENGLISH.getLanguage());
        this.c = new eff(1, -1, zy5Var.a, 1);
        dc5.b.getClass();
        this.d = xc5.a(context) >= 200400000 ? "com.google.android.gms.vision.ica" : "com.google.android.gms.vision.dynamite";
    }

    public q61(tf4 tf4Var, ix4 ix4Var, udc udcVar, wuf wufVar, boolean z) {
        this.b = tf4Var;
        this.c = ix4Var;
        this.d = udcVar;
        this.e = wufVar;
        this.a = z;
    }

    public q61(t65 t65Var, LinearLayout linearLayout, e5b e5bVar) {
        this.e = t65Var;
        this.d = new s65(fie.m(t65Var.d));
        this.b = linearLayout;
        this.c = e5bVar;
    }
}
