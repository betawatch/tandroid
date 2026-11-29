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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class q41 implements pjd {
    public static final v21 f = new v21();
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
    public q41(bq7 bq7Var) {
        Notification.Builder builder;
        String str;
        int i;
        Notification.BubbleMetadata bubbleMetadata;
        int i2;
        Notification.BubbleMetadata bubbleMetadata2;
        yf6 yf6Var;
        Bundle[] bundleArr;
        ArrayList arrayList;
        int i3;
        ArrayList arrayList2;
        this.e = new Bundle();
        this.d = bq7Var;
        Context context = bq7Var.a;
        ArrayList arrayList3 = bq7Var.G;
        ArrayList arrayList4 = bq7Var.c;
        ArrayList arrayList5 = bq7Var.d;
        this.b = context;
        if (Build.VERSION.SDK_INT >= 26) {
            builder = ks5.a(context, bq7Var.y);
            this.c = builder;
        } else {
            builder = new Notification.Builder(context);
            this.c = builder;
        }
        Notification notification = bq7Var.F;
        Context context2 = null;
        builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(bq7Var.e).setContentText(bq7Var.f).setContentInfo(null).setContentIntent(bq7Var.g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(bq7Var.i).setProgress(bq7Var.n, bq7Var.o, bq7Var.p);
        IconCompat iconCompat = bq7Var.h;
        builder.setLargeIcon(iconCompat == null ? null : tse.a(iconCompat, context));
        builder.setSubText(bq7Var.m).setUsesChronometer(false).setPriority(bq7Var.j);
        ArrayList arrayList6 = bq7Var.b;
        int size = arrayList6.size();
        int i4 = 0;
        while (true) {
            str = "android.support.allowGeneratedReplies";
            if (i4 >= size) {
                break;
            }
            Object obj = arrayList6.get(i4);
            i4++;
            qp7 qp7Var = (qp7) obj;
            IconCompat a = qp7Var.a();
            byte b = qp7Var.f;
            boolean z = qp7Var.d;
            Bundle bundle = qp7Var.a;
            ArrayList arrayList7 = arrayList6;
            int i5 = size;
            Notification.Action.Builder builder2 = new Notification.Action.Builder(a != null ? tse.a(a, context2) : context2, qp7Var.h, qp7Var.i);
            lc9[] lc9VarArr = qp7Var.c;
            if (lc9VarArr != null) {
                RemoteInput[] a2 = lc9.a(lc9VarArr);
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
                li0.l(builder2, z);
            }
            bundle2.putInt("android.support.action.semanticAction", b);
            if (i7 >= 28) {
                gp.A(builder2, b);
            }
            if (i7 >= 29) {
                rs.r(builder2);
            }
            if (i7 >= 31) {
                y00.t(builder2);
            }
            bundle2.putBoolean("android.support.action.showsUserInterface", qp7Var.e);
            builder2.addExtras(bundle2);
            ((Notification.Builder) this.c).addAction(builder2.build());
            arrayList6 = arrayList7;
            size = i5;
            context2 = null;
        }
        Bundle bundle3 = bq7Var.v;
        if (bundle3 != null) {
            ((Bundle) this.e).putAll(bundle3);
        }
        ((Notification.Builder) this.c).setShowWhen(bq7Var.k);
        ((Notification.Builder) this.c).setLocalOnly(bq7Var.t);
        ((Notification.Builder) this.c).setGroup(bq7Var.q);
        ((Notification.Builder) this.c).setSortKey(bq7Var.s);
        ((Notification.Builder) this.c).setGroupSummary(bq7Var.r);
        this.a = bq7Var.C;
        ((Notification.Builder) this.c).setCategory(bq7Var.u);
        ((Notification.Builder) this.c).setColor(bq7Var.w);
        ((Notification.Builder) this.c).setVisibility(bq7Var.x);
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
                    k98 k98Var = (k98) obj2;
                    CharSequence charSequence = k98Var.a;
                    String str2 = k98Var.c;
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
                    st stVar = new st(arrayList3.size() + arrayList2.size());
                    stVar.addAll(arrayList2);
                    stVar.addAll(arrayList3);
                    arrayList3 = new ArrayList(stVar);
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
            Bundle bundle4 = bq7Var.v;
            if (bundle4 == null) {
                bundle4 = new Bundle();
                bq7Var.v = bundle4;
            }
            Bundle bundle5 = bundle4.getBundle("android.car.EXTENSIONS");
            bundle5 = bundle5 == null ? new Bundle() : bundle5;
            Bundle bundle6 = new Bundle(bundle5);
            Bundle bundle7 = new Bundle();
            int i10 = 0;
            while (i10 < arrayList5.size()) {
                String num = Integer.toString(i10);
                qp7 qp7Var2 = (qp7) arrayList5.get(i10);
                Bundle bundle8 = new Bundle();
                IconCompat a3 = qp7Var2.a();
                Bundle bundle9 = qp7Var2.a;
                bundle8.putInt("icon", a3 != null ? a3.g() : 0);
                bundle8.putCharSequence("title", qp7Var2.h);
                bundle8.putParcelable("actionIntent", qp7Var2.i);
                Bundle bundle10 = new Bundle(bundle9);
                bundle10.putBoolean(str, qp7Var2.d);
                bundle8.putBundle("extras", bundle10);
                lc9[] lc9VarArr2 = qp7Var2.c;
                if (lc9VarArr2 == null) {
                    arrayList = arrayList5;
                    i3 = i10;
                    bundleArr = null;
                } else {
                    bundleArr = new Bundle[lc9VarArr2.length];
                    arrayList = arrayList5;
                    i3 = i10;
                    int i11 = 0;
                    while (i11 < lc9VarArr2.length) {
                        lc9 lc9Var = lc9VarArr2[i11];
                        int i12 = i11;
                        Bundle bundle11 = new Bundle();
                        lc9Var.getClass();
                        lc9[] lc9VarArr3 = lc9VarArr2;
                        String str3 = str;
                        bundle11.putString("resultKey", "extra_voice_reply");
                        bundle11.putCharSequence("label", lc9Var.a);
                        bundle11.putCharSequenceArray("choices", null);
                        bundle11.putBoolean("allowFreeFormInput", true);
                        bundle11.putBundle("extras", lc9Var.b);
                        HashSet hashSet = lc9Var.c;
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
                        lc9VarArr2 = lc9VarArr3;
                        str = str3;
                    }
                }
                String str4 = str;
                bundle8.putParcelableArray("remoteInputs", bundleArr);
                bundle8.putBoolean("showsUserInterface", qp7Var2.e);
                bundle8.putInt("semanticAction", qp7Var2.f);
                bundle7.putBundle(num, bundle8);
                i10 = i3 + 1;
                arrayList5 = arrayList;
                str = str4;
            }
            bundle5.putBundle("invisible_actions", bundle7);
            bundle6.putBundle("invisible_actions", bundle7);
            Bundle bundle12 = bq7Var.v;
            Bundle bundle13 = bundle12;
            if (bundle12 == null) {
                Bundle bundle14 = new Bundle();
                bq7Var.v = bundle14;
                bundle13 = bundle14;
            }
            bundle13.putBundle("android.car.EXTENSIONS", bundle5);
            ((Bundle) this.e).putBundle("android.car.EXTENSIONS", bundle6);
        }
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 24) {
            ((Notification.Builder) this.c).setExtras(bq7Var.v);
            li0.m((Notification.Builder) this.c);
        }
        if (i13 >= 26) {
            ks5.h((Notification.Builder) this.c);
            ks5.j((Notification.Builder) this.c);
            ks5.k((Notification.Builder) this.c, bq7Var.z);
            ks5.l((Notification.Builder) this.c, bq7Var.B);
            ks5.i((Notification.Builder) this.c, bq7Var.C ? 1 : 0);
            if (!TextUtils.isEmpty(bq7Var.y)) {
                bubbleMetadata = null;
                i = 0;
                ((Notification.Builder) this.c).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
                if (i13 >= 28) {
                    int size4 = arrayList4.size();
                    int i14 = i;
                    while (i14 < size4) {
                        Object obj4 = arrayList4.get(i14);
                        i14++;
                        k98 k98Var2 = (k98) obj4;
                        Notification.Builder builder3 = (Notification.Builder) this.c;
                        k98Var2.getClass();
                        gp.a(builder3, gp.G(k98Var2));
                    }
                }
                i2 = Build.VERSION.SDK_INT;
                if (i2 >= 29) {
                    return;
                }
                rs.o((Notification.Builder) this.c, bq7Var.D);
                Notification.Builder builder4 = (Notification.Builder) this.c;
                zp7 zp7Var = bq7Var.E;
                if (zp7Var != null) {
                    if (i2 >= 30) {
                        bubbleMetadata2 = yp7.a(zp7Var);
                    } else if (i2 == 29) {
                        bubbleMetadata2 = xp7.a(zp7Var);
                    }
                    rs.q(builder4, bubbleMetadata2);
                    yf6Var = bq7Var.A;
                    if (yf6Var == null) {
                        rs.u((Notification.Builder) this.c, yf6Var.b);
                        return;
                    }
                    return;
                }
                bubbleMetadata2 = bubbleMetadata;
                rs.q(builder4, bubbleMetadata2);
                yf6Var = bq7Var.A;
                if (yf6Var == null) {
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

    @Override // pjd
    public final ArrayList a(es5 es5Var) {
        Bitmap createBitmap;
        if (((cvd) this.e) == null) {
            zzb();
        }
        if (((cvd) this.e) == null) {
            throw new oi7("Waiting for the image labeling module to be downloaded. Please wait.", 14);
        }
        Bitmap bitmap = es5Var.a;
        hze.h(bitmap);
        int i = es5Var.d;
        int i2 = es5Var.b;
        int i3 = es5Var.c;
        if (i == 0) {
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3);
        } else {
            Matrix matrix = new Matrix();
            matrix.postRotate(i);
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3, matrix, true);
        }
        try {
            cvd cvdVar = (cvd) this.e;
            hze.h(cvdVar);
            gt7 gt7Var = new gt7(createBitmap);
            Parcel R = cvdVar.R();
            int i4 = vod.a;
            R.writeStrongBinder(gt7Var);
            R.writeInt(1);
            int r = m1f.r(R, 20293);
            m1f.q(R, 2, 4);
            R.writeInt(-1);
            m1f.s(R, r);
            Parcel T = cvdVar.T(R, 1);
            dke[] dkeVarArr = (dke[]) T.createTypedArray(dke.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            for (dke dkeVar : dkeVarArr) {
                arrayList.add(new co5(dkeVar.c, dkeVar.d, dkeVar.b, dkeVar.a));
            }
            return arrayList;
        } catch (RemoteException e) {
            throw new oi7("Failed to run legacy image labeler.", e);
        }
    }

    @Override // pjd
    public final void zzb() {
        zde g1eVar;
        String str = (String) this.d;
        Context context = (Context) this.b;
        Log.d("LegacyLabelDelegate", "Try to load legacy label module.");
        if (((cvd) this.e) == null) {
            try {
                IBinder b = eu3.c(context, eu3.b, str).b("com.google.android.gms.vision.label.ChimeraNativeImageLabelerCreator");
                int i = o6e.b;
                if (b == null) {
                    g1eVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator");
                    g1eVar = queryLocalInterface instanceof zde ? (zde) queryLocalInterface : new g1e(b, "com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator", (byte) 7);
                }
                cvd Z = ((g1e) g1eVar).Z(new gt7(context), (que) this.c);
                this.e = Z;
                if (Z != null || this.a) {
                    return;
                }
                Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                ew7.a(context);
                this.a = true;
            } catch (RemoteException e) {
                throw new oi7("Failed to create legacy image labeler.", e);
            } catch (bu3 e2) {
                if (str.equals("com.google.android.gms.vision.dynamite")) {
                    throw new oi7("Failed to load deprecated vision dynamite module.", e2);
                }
                if (this.a) {
                    return;
                }
                Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                ew7.a(context);
                this.a = true;
            }
        }
    }

    @Override // pjd
    public final void zzc() {
        cvd cvdVar = (cvd) this.e;
        if (cvdVar != null) {
            try {
                cvdVar.V(cvdVar.R(), 2);
            } catch (RemoteException e) {
                Log.e("LegacyLabelDelegate", "Failed to release legacy image labeler.", e);
            }
            this.e = null;
        }
    }

    public q41(Context context, fo5 fo5Var) {
        this.b = context;
        Locale.getDefault().getLanguage().equals(Locale.ENGLISH.getLanguage());
        this.c = new que(1, -1, fo5Var.a, 1);
        b25.b.getClass();
        this.d = u25.a(context) >= 200400000 ? "com.google.android.gms.vision.ica" : "com.google.android.gms.vision.dynamite";
    }

    public q41(h94 h94Var, np4 np4Var, wvb wvbVar, dmf dmfVar, boolean z) {
        this.b = h94Var;
        this.c = np4Var;
        this.d = wvbVar;
        this.e = dmfVar;
        this.a = z;
    }
}
