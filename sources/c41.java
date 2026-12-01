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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class c41 implements yld {
    public static final h21 f = new h21();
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
    public c41(as7 as7Var) {
        Notification.Builder builder;
        String str;
        int i;
        Notification.BubbleMetadata bubbleMetadata;
        int i2;
        Notification.BubbleMetadata bubbleMetadata2;
        gh6 gh6Var;
        Bundle[] bundleArr;
        ArrayList arrayList;
        int i3;
        ArrayList arrayList2;
        this.e = new Bundle();
        this.d = as7Var;
        Context context = as7Var.a;
        ArrayList arrayList3 = as7Var.G;
        ArrayList arrayList4 = as7Var.c;
        ArrayList arrayList5 = as7Var.d;
        this.b = context;
        if (Build.VERSION.SDK_INT >= 26) {
            builder = qt5.a(context, as7Var.y);
            this.c = builder;
        } else {
            builder = new Notification.Builder(context);
            this.c = builder;
        }
        Notification notification = as7Var.F;
        Context context2 = null;
        builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(as7Var.e).setContentText(as7Var.f).setContentInfo(null).setContentIntent(as7Var.g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(as7Var.i).setProgress(as7Var.n, as7Var.o, as7Var.p);
        IconCompat iconCompat = as7Var.h;
        builder.setLargeIcon(iconCompat == null ? null : kve.a(iconCompat, context));
        builder.setSubText(as7Var.m).setUsesChronometer(false).setPriority(as7Var.j);
        ArrayList arrayList6 = as7Var.b;
        int size = arrayList6.size();
        int i4 = 0;
        while (true) {
            str = "android.support.allowGeneratedReplies";
            if (i4 >= size) {
                break;
            }
            Object obj = arrayList6.get(i4);
            i4++;
            pr7 pr7Var = (pr7) obj;
            IconCompat a = pr7Var.a();
            byte b = pr7Var.f;
            boolean z = pr7Var.d;
            Bundle bundle = pr7Var.a;
            ArrayList arrayList7 = arrayList6;
            int i5 = size;
            Notification.Action.Builder builder2 = new Notification.Action.Builder(a != null ? kve.a(a, context2) : context2, pr7Var.h, pr7Var.i);
            me9[] me9VarArr = pr7Var.c;
            if (me9VarArr != null) {
                RemoteInput[] a2 = me9.a(me9VarArr);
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
                vh0.m(builder2, z);
            }
            bundle2.putInt("android.support.action.semanticAction", b);
            if (i7 >= 28) {
                fo.A(builder2, b);
            }
            if (i7 >= 29) {
                qr.r(builder2);
            }
            if (i7 >= 31) {
                hy.v(builder2);
            }
            bundle2.putBoolean("android.support.action.showsUserInterface", pr7Var.e);
            builder2.addExtras(bundle2);
            ((Notification.Builder) this.c).addAction(builder2.build());
            arrayList6 = arrayList7;
            size = i5;
            context2 = null;
        }
        Bundle bundle3 = as7Var.v;
        if (bundle3 != null) {
            ((Bundle) this.e).putAll(bundle3);
        }
        ((Notification.Builder) this.c).setShowWhen(as7Var.k);
        ((Notification.Builder) this.c).setLocalOnly(as7Var.t);
        ((Notification.Builder) this.c).setGroup(as7Var.q);
        ((Notification.Builder) this.c).setSortKey(as7Var.s);
        ((Notification.Builder) this.c).setGroupSummary(as7Var.r);
        this.a = as7Var.C;
        ((Notification.Builder) this.c).setCategory(as7Var.u);
        ((Notification.Builder) this.c).setColor(as7Var.w);
        ((Notification.Builder) this.c).setVisibility(as7Var.x);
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
                    kb8 kb8Var = (kb8) obj2;
                    CharSequence charSequence = kb8Var.a;
                    String str2 = kb8Var.c;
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
                    qs qsVar = new qs(arrayList3.size() + arrayList2.size());
                    qsVar.addAll(arrayList2);
                    qsVar.addAll(arrayList3);
                    arrayList3 = new ArrayList(qsVar);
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
            Bundle bundle4 = as7Var.v;
            if (bundle4 == null) {
                bundle4 = new Bundle();
                as7Var.v = bundle4;
            }
            Bundle bundle5 = bundle4.getBundle("android.car.EXTENSIONS");
            bundle5 = bundle5 == null ? new Bundle() : bundle5;
            Bundle bundle6 = new Bundle(bundle5);
            Bundle bundle7 = new Bundle();
            int i10 = 0;
            while (i10 < arrayList5.size()) {
                String num = Integer.toString(i10);
                pr7 pr7Var2 = (pr7) arrayList5.get(i10);
                Bundle bundle8 = new Bundle();
                IconCompat a3 = pr7Var2.a();
                Bundle bundle9 = pr7Var2.a;
                bundle8.putInt("icon", a3 != null ? a3.g() : 0);
                bundle8.putCharSequence("title", pr7Var2.h);
                bundle8.putParcelable("actionIntent", pr7Var2.i);
                Bundle bundle10 = new Bundle(bundle9);
                bundle10.putBoolean(str, pr7Var2.d);
                bundle8.putBundle("extras", bundle10);
                me9[] me9VarArr2 = pr7Var2.c;
                if (me9VarArr2 == null) {
                    arrayList = arrayList5;
                    i3 = i10;
                    bundleArr = null;
                } else {
                    bundleArr = new Bundle[me9VarArr2.length];
                    arrayList = arrayList5;
                    i3 = i10;
                    int i11 = 0;
                    while (i11 < me9VarArr2.length) {
                        me9 me9Var = me9VarArr2[i11];
                        int i12 = i11;
                        Bundle bundle11 = new Bundle();
                        me9Var.getClass();
                        me9[] me9VarArr3 = me9VarArr2;
                        String str3 = str;
                        bundle11.putString("resultKey", "extra_voice_reply");
                        bundle11.putCharSequence("label", me9Var.a);
                        bundle11.putCharSequenceArray("choices", null);
                        bundle11.putBoolean("allowFreeFormInput", true);
                        bundle11.putBundle("extras", me9Var.b);
                        HashSet hashSet = me9Var.c;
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
                        me9VarArr2 = me9VarArr3;
                        str = str3;
                    }
                }
                String str4 = str;
                bundle8.putParcelableArray("remoteInputs", bundleArr);
                bundle8.putBoolean("showsUserInterface", pr7Var2.e);
                bundle8.putInt("semanticAction", pr7Var2.f);
                bundle7.putBundle(num, bundle8);
                i10 = i3 + 1;
                arrayList5 = arrayList;
                str = str4;
            }
            bundle5.putBundle("invisible_actions", bundle7);
            bundle6.putBundle("invisible_actions", bundle7);
            Bundle bundle12 = as7Var.v;
            Bundle bundle13 = bundle12;
            if (bundle12 == null) {
                Bundle bundle14 = new Bundle();
                as7Var.v = bundle14;
                bundle13 = bundle14;
            }
            bundle13.putBundle("android.car.EXTENSIONS", bundle5);
            ((Bundle) this.e).putBundle("android.car.EXTENSIONS", bundle6);
        }
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 24) {
            ((Notification.Builder) this.c).setExtras(as7Var.v);
            vh0.n((Notification.Builder) this.c);
        }
        if (i13 >= 26) {
            qt5.h((Notification.Builder) this.c);
            qt5.j((Notification.Builder) this.c);
            qt5.k((Notification.Builder) this.c, as7Var.z);
            qt5.l((Notification.Builder) this.c, as7Var.B);
            qt5.i((Notification.Builder) this.c, as7Var.C ? 1 : 0);
            if (!TextUtils.isEmpty(as7Var.y)) {
                bubbleMetadata = null;
                i = 0;
                ((Notification.Builder) this.c).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
                if (i13 >= 28) {
                    int size4 = arrayList4.size();
                    int i14 = i;
                    while (i14 < size4) {
                        Object obj4 = arrayList4.get(i14);
                        i14++;
                        kb8 kb8Var2 = (kb8) obj4;
                        Notification.Builder builder3 = (Notification.Builder) this.c;
                        kb8Var2.getClass();
                        fo.a(builder3, fo.G(kb8Var2));
                    }
                }
                i2 = Build.VERSION.SDK_INT;
                if (i2 >= 29) {
                    return;
                }
                qr.o((Notification.Builder) this.c, as7Var.D);
                Notification.Builder builder4 = (Notification.Builder) this.c;
                yr7 yr7Var = as7Var.E;
                if (yr7Var != null) {
                    if (i2 >= 30) {
                        bubbleMetadata2 = xr7.a(yr7Var);
                    } else if (i2 == 29) {
                        bubbleMetadata2 = wr7.a(yr7Var);
                    }
                    qr.q(builder4, bubbleMetadata2);
                    gh6Var = as7Var.A;
                    if (gh6Var == null) {
                        qr.u((Notification.Builder) this.c, gh6Var.b);
                        return;
                    }
                    return;
                }
                bubbleMetadata2 = bubbleMetadata;
                qr.q(builder4, bubbleMetadata2);
                gh6Var = as7Var.A;
                if (gh6Var == null) {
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

    @Override // yld
    public final ArrayList a(jt5 jt5Var) {
        Bitmap createBitmap;
        if (((lxd) this.e) == null) {
            zzb();
        }
        if (((lxd) this.e) == null) {
            throw new wj7("Waiting for the image labeling module to be downloaded. Please wait.", 14);
        }
        Bitmap bitmap = jt5Var.a;
        w1f.h(bitmap);
        int i = jt5Var.d;
        int i2 = jt5Var.b;
        int i3 = jt5Var.c;
        if (i == 0) {
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3);
        } else {
            Matrix matrix = new Matrix();
            matrix.postRotate(i);
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3, matrix, true);
        }
        try {
            lxd lxdVar = (lxd) this.e;
            w1f.h(lxdVar);
            iv7 iv7Var = new iv7(createBitmap);
            Parcel R = lxdVar.R();
            int i4 = erd.a;
            R.writeStrongBinder(iv7Var);
            R.writeInt(1);
            int r = x3f.r(R, 20293);
            x3f.q(R, 2, 4);
            R.writeInt(-1);
            x3f.s(R, r);
            Parcel T = lxdVar.T(R, 1);
            lme[] lmeVarArr = (lme[]) T.createTypedArray(lme.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            for (lme lmeVar : lmeVarArr) {
                arrayList.add(new ip5(lmeVar.c, lmeVar.d, lmeVar.b, lmeVar.a));
            }
            return arrayList;
        } catch (RemoteException e) {
            throw new wj7("Failed to run legacy image labeler.", e);
        }
    }

    @Override // yld
    public final void zzb() {
        hge o3eVar;
        String str = (String) this.d;
        Context context = (Context) this.b;
        Log.d("LegacyLabelDelegate", "Try to load legacy label module.");
        if (((lxd) this.e) == null) {
            try {
                IBinder b = eu3.c(context, eu3.b, str).b("com.google.android.gms.vision.label.ChimeraNativeImageLabelerCreator");
                int i = x8e.b;
                if (b == null) {
                    o3eVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator");
                    o3eVar = queryLocalInterface instanceof hge ? (hge) queryLocalInterface : new o3e(b, "com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator", (byte) 7);
                }
                lxd Z = ((o3e) o3eVar).Z(new iv7(context), (zwe) this.c);
                this.e = Z;
                if (Z != null || this.a) {
                    return;
                }
                Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                gy7.a(context);
                this.a = true;
            } catch (RemoteException e) {
                throw new wj7("Failed to create legacy image labeler.", e);
            } catch (bu3 e2) {
                if (str.equals("com.google.android.gms.vision.dynamite")) {
                    throw new wj7("Failed to load deprecated vision dynamite module.", e2);
                }
                if (this.a) {
                    return;
                }
                Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                gy7.a(context);
                this.a = true;
            }
        }
    }

    @Override // yld
    public final void zzc() {
        lxd lxdVar = (lxd) this.e;
        if (lxdVar != null) {
            try {
                lxdVar.V(lxdVar.R(), 2);
            } catch (RemoteException e) {
                Log.e("LegacyLabelDelegate", "Failed to release legacy image labeler.", e);
            }
            this.e = null;
        }
    }

    public c41(Context context, lp5 lp5Var) {
        this.b = context;
        Locale.getDefault().getLanguage().equals(Locale.ENGLISH.getLanguage());
        this.c = new zwe(1, -1, lp5Var.a, 1);
        z25.b.getClass();
        this.d = s35.a(context) >= 200400000 ? "com.google.android.gms.vision.ica" : "com.google.android.gms.vision.dynamite";
    }

    public c41(l94 l94Var, kq4 kq4Var, xxb xxbVar, lof lofVar, boolean z) {
        this.b = l94Var;
        this.c = kq4Var;
        this.d = xxbVar;
        this.e = lofVar;
        this.a = z;
    }
}
