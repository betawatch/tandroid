// default package

import android.app.Notification;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class o41 implements ymd {
    public static final t21 f = new t21();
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
    public o41(qs7 qs7Var) {
        Notification.Builder builder;
        String str;
        int i;
        Notification.BubbleMetadata bubbleMetadata;
        int i2;
        Notification.BubbleMetadata bubbleMetadata2;
        zh6 zh6Var;
        Bundle[] bundleArr;
        ArrayList arrayList;
        int i3;
        ArrayList arrayList2;
        this.e = new Bundle();
        this.d = qs7Var;
        Context context = qs7Var.a;
        ArrayList arrayList3 = qs7Var.G;
        ArrayList arrayList4 = qs7Var.c;
        ArrayList arrayList5 = qs7Var.d;
        this.b = context;
        if (Build.VERSION.SDK_INT >= 26) {
            builder = ju5.a(context, qs7Var.y);
            this.c = builder;
        } else {
            builder = new Notification.Builder(context);
            this.c = builder;
        }
        Notification notification = qs7Var.F;
        Context context2 = null;
        builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(qs7Var.e).setContentText(qs7Var.f).setContentInfo(null).setContentIntent(qs7Var.g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(qs7Var.i).setProgress(qs7Var.n, qs7Var.o, qs7Var.p);
        IconCompat iconCompat = qs7Var.h;
        builder.setLargeIcon(iconCompat == null ? null : iwe.a(iconCompat, context));
        builder.setSubText(qs7Var.m).setUsesChronometer(false).setPriority(qs7Var.j);
        ArrayList arrayList6 = qs7Var.b;
        int size = arrayList6.size();
        int i4 = 0;
        while (true) {
            str = "android.support.allowGeneratedReplies";
            if (i4 >= size) {
                break;
            }
            Object obj = arrayList6.get(i4);
            i4++;
            fs7 fs7Var = (fs7) obj;
            IconCompat a = fs7Var.a();
            byte b = fs7Var.f;
            boolean z = fs7Var.d;
            Bundle bundle = fs7Var.a;
            ArrayList arrayList7 = arrayList6;
            int i5 = size;
            Notification.Action.Builder builder2 = new Notification.Action.Builder(a != null ? iwe.a(a, context2) : context2, fs7Var.h, fs7Var.i);
            cf9[] cf9VarArr = fs7Var.c;
            if (cf9VarArr != null) {
                RemoteInput[] a2 = cf9.a(cf9VarArr);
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
                ii0.m(builder2, z);
            }
            bundle2.putInt("android.support.action.semanticAction", b);
            if (i7 >= 28) {
                so.A(builder2, b);
            }
            if (i7 >= 29) {
                ds.r(builder2);
            }
            if (i7 >= 31) {
                uy.v(builder2);
            }
            bundle2.putBoolean("android.support.action.showsUserInterface", fs7Var.e);
            builder2.addExtras(bundle2);
            ((Notification.Builder) this.c).addAction(builder2.build());
            arrayList6 = arrayList7;
            size = i5;
            context2 = null;
        }
        Bundle bundle3 = qs7Var.v;
        if (bundle3 != null) {
            ((Bundle) this.e).putAll(bundle3);
        }
        ((Notification.Builder) this.c).setShowWhen(qs7Var.k);
        ((Notification.Builder) this.c).setLocalOnly(qs7Var.t);
        ((Notification.Builder) this.c).setGroup(qs7Var.q);
        ((Notification.Builder) this.c).setSortKey(qs7Var.s);
        ((Notification.Builder) this.c).setGroupSummary(qs7Var.r);
        this.a = qs7Var.C;
        ((Notification.Builder) this.c).setCategory(qs7Var.u);
        ((Notification.Builder) this.c).setColor(qs7Var.w);
        ((Notification.Builder) this.c).setVisibility(qs7Var.x);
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
                    ac8 ac8Var = (ac8) obj2;
                    CharSequence charSequence = ac8Var.a;
                    String str2 = ac8Var.c;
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
                    dt dtVar = new dt(arrayList3.size() + arrayList2.size());
                    dtVar.addAll(arrayList2);
                    dtVar.addAll(arrayList3);
                    arrayList3 = new ArrayList(dtVar);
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
            Bundle bundle4 = qs7Var.v;
            if (bundle4 == null) {
                bundle4 = new Bundle();
                qs7Var.v = bundle4;
            }
            Bundle bundle5 = bundle4.getBundle("android.car.EXTENSIONS");
            bundle5 = bundle5 == null ? new Bundle() : bundle5;
            Bundle bundle6 = new Bundle(bundle5);
            Bundle bundle7 = new Bundle();
            int i10 = 0;
            while (i10 < arrayList5.size()) {
                String num = Integer.toString(i10);
                fs7 fs7Var2 = (fs7) arrayList5.get(i10);
                Bundle bundle8 = new Bundle();
                IconCompat a3 = fs7Var2.a();
                Bundle bundle9 = fs7Var2.a;
                bundle8.putInt("icon", a3 != null ? a3.g() : 0);
                bundle8.putCharSequence("title", fs7Var2.h);
                bundle8.putParcelable("actionIntent", fs7Var2.i);
                Bundle bundle10 = new Bundle(bundle9);
                bundle10.putBoolean(str, fs7Var2.d);
                bundle8.putBundle("extras", bundle10);
                cf9[] cf9VarArr2 = fs7Var2.c;
                if (cf9VarArr2 == null) {
                    arrayList = arrayList5;
                    i3 = i10;
                    bundleArr = null;
                } else {
                    bundleArr = new Bundle[cf9VarArr2.length];
                    arrayList = arrayList5;
                    i3 = i10;
                    int i11 = 0;
                    while (i11 < cf9VarArr2.length) {
                        cf9 cf9Var = cf9VarArr2[i11];
                        int i12 = i11;
                        Bundle bundle11 = new Bundle();
                        cf9Var.getClass();
                        cf9[] cf9VarArr3 = cf9VarArr2;
                        String str3 = str;
                        bundle11.putString("resultKey", "extra_voice_reply");
                        bundle11.putCharSequence("label", cf9Var.a);
                        bundle11.putCharSequenceArray("choices", null);
                        bundle11.putBoolean("allowFreeFormInput", true);
                        bundle11.putBundle("extras", cf9Var.b);
                        HashSet hashSet = cf9Var.c;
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
                        cf9VarArr2 = cf9VarArr3;
                        str = str3;
                    }
                }
                String str4 = str;
                bundle8.putParcelableArray("remoteInputs", bundleArr);
                bundle8.putBoolean("showsUserInterface", fs7Var2.e);
                bundle8.putInt("semanticAction", fs7Var2.f);
                bundle7.putBundle(num, bundle8);
                i10 = i3 + 1;
                arrayList5 = arrayList;
                str = str4;
            }
            bundle5.putBundle("invisible_actions", bundle7);
            bundle6.putBundle("invisible_actions", bundle7);
            Bundle bundle12 = qs7Var.v;
            Bundle bundle13 = bundle12;
            if (bundle12 == null) {
                Bundle bundle14 = new Bundle();
                qs7Var.v = bundle14;
                bundle13 = bundle14;
            }
            bundle13.putBundle("android.car.EXTENSIONS", bundle5);
            ((Bundle) this.e).putBundle("android.car.EXTENSIONS", bundle6);
        }
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 24) {
            ((Notification.Builder) this.c).setExtras(qs7Var.v);
            ii0.n((Notification.Builder) this.c);
        }
        if (i13 >= 26) {
            ju5.h((Notification.Builder) this.c);
            ju5.j((Notification.Builder) this.c);
            ju5.k((Notification.Builder) this.c, qs7Var.z);
            ju5.l((Notification.Builder) this.c, qs7Var.B);
            ju5.i((Notification.Builder) this.c, qs7Var.C ? 1 : 0);
            if (!TextUtils.isEmpty(qs7Var.y)) {
                bubbleMetadata = null;
                i = 0;
                ((Notification.Builder) this.c).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
                if (i13 >= 28) {
                    int size4 = arrayList4.size();
                    int i14 = i;
                    while (i14 < size4) {
                        Object obj4 = arrayList4.get(i14);
                        i14++;
                        ac8 ac8Var2 = (ac8) obj4;
                        Notification.Builder builder3 = (Notification.Builder) this.c;
                        ac8Var2.getClass();
                        so.a(builder3, so.G(ac8Var2));
                    }
                }
                i2 = Build.VERSION.SDK_INT;
                if (i2 >= 29) {
                    return;
                }
                ds.o((Notification.Builder) this.c, qs7Var.D);
                Notification.Builder builder4 = (Notification.Builder) this.c;
                os7 os7Var = qs7Var.E;
                if (os7Var != null) {
                    if (i2 >= 30) {
                        bubbleMetadata2 = ns7.a(os7Var);
                    } else if (i2 == 29) {
                        bubbleMetadata2 = ms7.a(os7Var);
                    }
                    ds.q(builder4, bubbleMetadata2);
                    zh6Var = qs7Var.A;
                    if (zh6Var == null) {
                        ds.u((Notification.Builder) this.c, zh6Var.b);
                        return;
                    }
                    return;
                }
                bubbleMetadata2 = bubbleMetadata;
                ds.q(builder4, bubbleMetadata2);
                zh6Var = qs7Var.A;
                if (zh6Var == null) {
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

    public static void b(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -4;
    }

    @Override // ymd
    public final ArrayList a(cu5 cu5Var) {
        Bitmap createBitmap;
        if (((lyd) this.e) == null) {
            zzb();
        }
        if (((lyd) this.e) == null) {
            throw new pk7("Waiting for the image labeling module to be downloaded. Please wait.", 14);
        }
        Bitmap bitmap = cu5Var.a;
        u2f.h(bitmap);
        int i = cu5Var.d;
        int i2 = cu5Var.b;
        int i3 = cu5Var.c;
        if (i == 0) {
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3);
        } else {
            Matrix matrix = new Matrix();
            matrix.postRotate(i);
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3, matrix, true);
        }
        try {
            lyd lydVar = (lyd) this.e;
            u2f.h(lydVar);
            yv7 yv7Var = new yv7(createBitmap);
            Parcel R = lydVar.R();
            int i4 = esd.a;
            R.writeStrongBinder(yv7Var);
            R.writeInt(1);
            int r = v4f.r(R, 20293);
            v4f.q(R, 2, 4);
            R.writeInt(-1);
            v4f.s(R, r);
            Parcel T = lydVar.T(R, 1);
            kne[] kneVarArr = (kne[]) T.createTypedArray(kne.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            for (kne kneVar : kneVarArr) {
                arrayList.add(new bq5(kneVar.c, kneVar.d, kneVar.b, kneVar.a));
            }
            return arrayList;
        } catch (RemoteException e) {
            throw new pk7("Failed to run legacy image labeler.", e);
        }
    }

    @Override // ymd
    public final void zzb() {
        ghe o4eVar;
        String str = (String) this.d;
        Context context = (Context) this.b;
        Log.d("LegacyLabelDelegate", "Try to load legacy label module.");
        if (((lyd) this.e) == null) {
            try {
                IBinder b = xu3.c(context, xu3.b, str).b("com.google.android.gms.vision.label.ChimeraNativeImageLabelerCreator");
                int i = w9e.b;
                if (b == null) {
                    o4eVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator");
                    o4eVar = queryLocalInterface instanceof ghe ? (ghe) queryLocalInterface : new o4e(b, "com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator", (byte) 7);
                }
                lyd Z = ((o4e) o4eVar).Z(new yv7(context), (xxe) this.c);
                this.e = Z;
                if (Z != null || this.a) {
                    return;
                }
                Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                wy7.a(context);
                this.a = true;
            } catch (RemoteException e) {
                throw new pk7("Failed to create legacy image labeler.", e);
            } catch (uu3 e2) {
                if (str.equals("com.google.android.gms.vision.dynamite")) {
                    throw new pk7("Failed to load deprecated vision dynamite module.", e2);
                }
                if (this.a) {
                    return;
                }
                Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                wy7.a(context);
                this.a = true;
            }
        }
    }

    @Override // ymd
    public final void zzc() {
        lyd lydVar = (lyd) this.e;
        if (lydVar != null) {
            try {
                lydVar.V(lydVar.R(), 2);
            } catch (RemoteException e) {
                Log.e("LegacyLabelDelegate", "Failed to release legacy image labeler.", e);
            }
            this.e = null;
        }
    }

    public o41(Context context, eq5 eq5Var) {
        this.b = context;
        Locale.getDefault().getLanguage().equals(Locale.ENGLISH.getLanguage());
        this.c = new xxe(1, -1, eq5Var.a, 1);
        s35.b.getClass();
        this.d = l45.a(context) >= 200400000 ? "com.google.android.gms.vision.ica" : "com.google.android.gms.vision.dynamite";
    }

    public o41(ea4 ea4Var, cr4 cr4Var, ryb rybVar, lpf lpfVar, boolean z) {
        this.b = ea4Var;
        this.c = cr4Var;
        this.d = rybVar;
        this.e = lpfVar;
        this.a = z;
    }
}
