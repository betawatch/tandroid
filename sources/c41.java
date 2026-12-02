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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class c41 implements zld {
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
    public c41(bs7 bs7Var) {
        Notification.Builder builder;
        String str;
        int i;
        Notification.BubbleMetadata bubbleMetadata;
        int i2;
        Notification.BubbleMetadata bubbleMetadata2;
        fh6 fh6Var;
        Bundle[] bundleArr;
        ArrayList arrayList;
        int i3;
        ArrayList arrayList2;
        this.e = new Bundle();
        this.d = bs7Var;
        Context context = bs7Var.a;
        ArrayList arrayList3 = bs7Var.G;
        ArrayList arrayList4 = bs7Var.c;
        ArrayList arrayList5 = bs7Var.d;
        this.b = context;
        if (Build.VERSION.SDK_INT >= 26) {
            builder = pt5.a(context, bs7Var.y);
            this.c = builder;
        } else {
            builder = new Notification.Builder(context);
            this.c = builder;
        }
        Notification notification = bs7Var.F;
        Context context2 = null;
        builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(bs7Var.e).setContentText(bs7Var.f).setContentInfo(null).setContentIntent(bs7Var.g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(bs7Var.i).setProgress(bs7Var.n, bs7Var.o, bs7Var.p);
        IconCompat iconCompat = bs7Var.h;
        builder.setLargeIcon(iconCompat == null ? null : lve.a(iconCompat, context));
        builder.setSubText(bs7Var.m).setUsesChronometer(false).setPriority(bs7Var.j);
        ArrayList arrayList6 = bs7Var.b;
        int size = arrayList6.size();
        int i4 = 0;
        while (true) {
            str = "android.support.allowGeneratedReplies";
            if (i4 >= size) {
                break;
            }
            Object obj = arrayList6.get(i4);
            i4++;
            qr7 qr7Var = (qr7) obj;
            IconCompat a = qr7Var.a();
            byte b = qr7Var.f;
            boolean z = qr7Var.d;
            Bundle bundle = qr7Var.a;
            ArrayList arrayList7 = arrayList6;
            int i5 = size;
            Notification.Action.Builder builder2 = new Notification.Action.Builder(a != null ? lve.a(a, context2) : context2, qr7Var.h, qr7Var.i);
            ne9[] ne9VarArr = qr7Var.c;
            if (ne9VarArr != null) {
                RemoteInput[] a2 = ne9.a(ne9VarArr);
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
            bundle2.putBoolean("android.support.action.showsUserInterface", qr7Var.e);
            builder2.addExtras(bundle2);
            ((Notification.Builder) this.c).addAction(builder2.build());
            arrayList6 = arrayList7;
            size = i5;
            context2 = null;
        }
        Bundle bundle3 = bs7Var.v;
        if (bundle3 != null) {
            ((Bundle) this.e).putAll(bundle3);
        }
        ((Notification.Builder) this.c).setShowWhen(bs7Var.k);
        ((Notification.Builder) this.c).setLocalOnly(bs7Var.t);
        ((Notification.Builder) this.c).setGroup(bs7Var.q);
        ((Notification.Builder) this.c).setSortKey(bs7Var.s);
        ((Notification.Builder) this.c).setGroupSummary(bs7Var.r);
        this.a = bs7Var.C;
        ((Notification.Builder) this.c).setCategory(bs7Var.u);
        ((Notification.Builder) this.c).setColor(bs7Var.w);
        ((Notification.Builder) this.c).setVisibility(bs7Var.x);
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
                    lb8 lb8Var = (lb8) obj2;
                    CharSequence charSequence = lb8Var.a;
                    String str2 = lb8Var.c;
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
            Bundle bundle4 = bs7Var.v;
            if (bundle4 == null) {
                bundle4 = new Bundle();
                bs7Var.v = bundle4;
            }
            Bundle bundle5 = bundle4.getBundle("android.car.EXTENSIONS");
            bundle5 = bundle5 == null ? new Bundle() : bundle5;
            Bundle bundle6 = new Bundle(bundle5);
            Bundle bundle7 = new Bundle();
            int i10 = 0;
            while (i10 < arrayList5.size()) {
                String num = Integer.toString(i10);
                qr7 qr7Var2 = (qr7) arrayList5.get(i10);
                Bundle bundle8 = new Bundle();
                IconCompat a3 = qr7Var2.a();
                Bundle bundle9 = qr7Var2.a;
                bundle8.putInt("icon", a3 != null ? a3.g() : 0);
                bundle8.putCharSequence("title", qr7Var2.h);
                bundle8.putParcelable("actionIntent", qr7Var2.i);
                Bundle bundle10 = new Bundle(bundle9);
                bundle10.putBoolean(str, qr7Var2.d);
                bundle8.putBundle("extras", bundle10);
                ne9[] ne9VarArr2 = qr7Var2.c;
                if (ne9VarArr2 == null) {
                    arrayList = arrayList5;
                    i3 = i10;
                    bundleArr = null;
                } else {
                    bundleArr = new Bundle[ne9VarArr2.length];
                    arrayList = arrayList5;
                    i3 = i10;
                    int i11 = 0;
                    while (i11 < ne9VarArr2.length) {
                        ne9 ne9Var = ne9VarArr2[i11];
                        int i12 = i11;
                        Bundle bundle11 = new Bundle();
                        ne9Var.getClass();
                        ne9[] ne9VarArr3 = ne9VarArr2;
                        String str3 = str;
                        bundle11.putString("resultKey", "extra_voice_reply");
                        bundle11.putCharSequence("label", ne9Var.a);
                        bundle11.putCharSequenceArray("choices", null);
                        bundle11.putBoolean("allowFreeFormInput", true);
                        bundle11.putBundle("extras", ne9Var.b);
                        HashSet hashSet = ne9Var.c;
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
                        ne9VarArr2 = ne9VarArr3;
                        str = str3;
                    }
                }
                String str4 = str;
                bundle8.putParcelableArray("remoteInputs", bundleArr);
                bundle8.putBoolean("showsUserInterface", qr7Var2.e);
                bundle8.putInt("semanticAction", qr7Var2.f);
                bundle7.putBundle(num, bundle8);
                i10 = i3 + 1;
                arrayList5 = arrayList;
                str = str4;
            }
            bundle5.putBundle("invisible_actions", bundle7);
            bundle6.putBundle("invisible_actions", bundle7);
            Bundle bundle12 = bs7Var.v;
            Bundle bundle13 = bundle12;
            if (bundle12 == null) {
                Bundle bundle14 = new Bundle();
                bs7Var.v = bundle14;
                bundle13 = bundle14;
            }
            bundle13.putBundle("android.car.EXTENSIONS", bundle5);
            ((Bundle) this.e).putBundle("android.car.EXTENSIONS", bundle6);
        }
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 24) {
            ((Notification.Builder) this.c).setExtras(bs7Var.v);
            vh0.n((Notification.Builder) this.c);
        }
        if (i13 >= 26) {
            pt5.h((Notification.Builder) this.c);
            pt5.j((Notification.Builder) this.c);
            pt5.k((Notification.Builder) this.c, bs7Var.z);
            pt5.l((Notification.Builder) this.c, bs7Var.B);
            pt5.i((Notification.Builder) this.c, bs7Var.C ? 1 : 0);
            if (!TextUtils.isEmpty(bs7Var.y)) {
                bubbleMetadata = null;
                i = 0;
                ((Notification.Builder) this.c).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
                if (i13 >= 28) {
                    int size4 = arrayList4.size();
                    int i14 = i;
                    while (i14 < size4) {
                        Object obj4 = arrayList4.get(i14);
                        i14++;
                        lb8 lb8Var2 = (lb8) obj4;
                        Notification.Builder builder3 = (Notification.Builder) this.c;
                        lb8Var2.getClass();
                        fo.a(builder3, fo.G(lb8Var2));
                    }
                }
                i2 = Build.VERSION.SDK_INT;
                if (i2 >= 29) {
                    return;
                }
                qr.o((Notification.Builder) this.c, bs7Var.D);
                Notification.Builder builder4 = (Notification.Builder) this.c;
                zr7 zr7Var = bs7Var.E;
                if (zr7Var != null) {
                    if (i2 >= 30) {
                        bubbleMetadata2 = yr7.a(zr7Var);
                    } else if (i2 == 29) {
                        bubbleMetadata2 = xr7.a(zr7Var);
                    }
                    qr.q(builder4, bubbleMetadata2);
                    fh6Var = bs7Var.A;
                    if (fh6Var == null) {
                        qr.u((Notification.Builder) this.c, fh6Var.b);
                        return;
                    }
                    return;
                }
                bubbleMetadata2 = bubbleMetadata;
                qr.q(builder4, bubbleMetadata2);
                fh6Var = bs7Var.A;
                if (fh6Var == null) {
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

    @Override // zld
    public final ArrayList a(it5 it5Var) {
        Bitmap createBitmap;
        if (((mxd) this.e) == null) {
            zzb();
        }
        if (((mxd) this.e) == null) {
            throw new wj7("Waiting for the image labeling module to be downloaded. Please wait.", 14);
        }
        Bitmap bitmap = it5Var.a;
        x1f.h(bitmap);
        int i = it5Var.d;
        int i2 = it5Var.b;
        int i3 = it5Var.c;
        if (i == 0) {
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3);
        } else {
            Matrix matrix = new Matrix();
            matrix.postRotate(i);
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3, matrix, true);
        }
        try {
            mxd mxdVar = (mxd) this.e;
            x1f.h(mxdVar);
            jv7 jv7Var = new jv7(createBitmap);
            Parcel R = mxdVar.R();
            int i4 = frd.a;
            R.writeStrongBinder(jv7Var);
            R.writeInt(1);
            int r = y3f.r(R, 20293);
            y3f.q(R, 2, 4);
            R.writeInt(-1);
            y3f.s(R, r);
            Parcel T = mxdVar.T(R, 1);
            mme[] mmeVarArr = (mme[]) T.createTypedArray(mme.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            for (mme mmeVar : mmeVarArr) {
                arrayList.add(new hp5(mmeVar.c, mmeVar.d, mmeVar.b, mmeVar.a));
            }
            return arrayList;
        } catch (RemoteException e) {
            throw new wj7("Failed to run legacy image labeler.", e);
        }
    }

    @Override // zld
    public final void zzb() {
        ige p3eVar;
        String str = (String) this.d;
        Context context = (Context) this.b;
        Log.d("LegacyLabelDelegate", "Try to load legacy label module.");
        if (((mxd) this.e) == null) {
            try {
                IBinder b = du3.c(context, du3.b, str).b("com.google.android.gms.vision.label.ChimeraNativeImageLabelerCreator");
                int i = y8e.b;
                if (b == null) {
                    p3eVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator");
                    p3eVar = queryLocalInterface instanceof ige ? (ige) queryLocalInterface : new p3e(b, "com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator", (byte) 7);
                }
                mxd Z = ((p3e) p3eVar).Z(new jv7(context), (axe) this.c);
                this.e = Z;
                if (Z != null || this.a) {
                    return;
                }
                Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                hy7.a(context);
                this.a = true;
            } catch (RemoteException e) {
                throw new wj7("Failed to create legacy image labeler.", e);
            } catch (au3 e2) {
                if (str.equals("com.google.android.gms.vision.dynamite")) {
                    throw new wj7("Failed to load deprecated vision dynamite module.", e2);
                }
                if (this.a) {
                    return;
                }
                Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                hy7.a(context);
                this.a = true;
            }
        }
    }

    @Override // zld
    public final void zzc() {
        mxd mxdVar = (mxd) this.e;
        if (mxdVar != null) {
            try {
                mxdVar.V(mxdVar.R(), 2);
            } catch (RemoteException e) {
                Log.e("LegacyLabelDelegate", "Failed to release legacy image labeler.", e);
            }
            this.e = null;
        }
    }

    public c41(Context context, kp5 kp5Var) {
        this.b = context;
        Locale.getDefault().getLanguage().equals(Locale.ENGLISH.getLanguage());
        this.c = new axe(1, -1, kp5Var.a, 1);
        y25.b.getClass();
        this.d = r35.a(context) >= 200400000 ? "com.google.android.gms.vision.ica" : "com.google.android.gms.vision.dynamite";
    }

    public c41(k94 k94Var, jq4 jq4Var, zxb zxbVar, mof mofVar, boolean z) {
        this.b = k94Var;
        this.c = jq4Var;
        this.d = zxbVar;
        this.e = mofVar;
        this.a = z;
    }
}
