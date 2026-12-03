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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class o41 implements zmd {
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
    public o41(rs7 rs7Var) {
        Notification.Builder builder;
        String str;
        int i;
        Notification.BubbleMetadata bubbleMetadata;
        int i2;
        Notification.BubbleMetadata bubbleMetadata2;
        ai6 ai6Var;
        Bundle[] bundleArr;
        ArrayList arrayList;
        int i3;
        ArrayList arrayList2;
        this.e = new Bundle();
        this.d = rs7Var;
        Context context = rs7Var.a;
        ArrayList arrayList3 = rs7Var.G;
        ArrayList arrayList4 = rs7Var.c;
        ArrayList arrayList5 = rs7Var.d;
        this.b = context;
        if (Build.VERSION.SDK_INT >= 26) {
            builder = ku5.a(context, rs7Var.y);
            this.c = builder;
        } else {
            builder = new Notification.Builder(context);
            this.c = builder;
        }
        Notification notification = rs7Var.F;
        Context context2 = null;
        builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(rs7Var.e).setContentText(rs7Var.f).setContentInfo(null).setContentIntent(rs7Var.g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(rs7Var.i).setProgress(rs7Var.n, rs7Var.o, rs7Var.p);
        IconCompat iconCompat = rs7Var.h;
        builder.setLargeIcon(iconCompat == null ? null : jwe.a(iconCompat, context));
        builder.setSubText(rs7Var.m).setUsesChronometer(false).setPriority(rs7Var.j);
        ArrayList arrayList6 = rs7Var.b;
        int size = arrayList6.size();
        int i4 = 0;
        while (true) {
            str = "android.support.allowGeneratedReplies";
            if (i4 >= size) {
                break;
            }
            Object obj = arrayList6.get(i4);
            i4++;
            gs7 gs7Var = (gs7) obj;
            IconCompat a = gs7Var.a();
            byte b = gs7Var.f;
            boolean z = gs7Var.d;
            Bundle bundle = gs7Var.a;
            ArrayList arrayList7 = arrayList6;
            int i5 = size;
            Notification.Action.Builder builder2 = new Notification.Action.Builder(a != null ? jwe.a(a, context2) : context2, gs7Var.h, gs7Var.i);
            df9[] df9VarArr = gs7Var.c;
            if (df9VarArr != null) {
                RemoteInput[] a2 = df9.a(df9VarArr);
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
            bundle2.putBoolean("android.support.action.showsUserInterface", gs7Var.e);
            builder2.addExtras(bundle2);
            ((Notification.Builder) this.c).addAction(builder2.build());
            arrayList6 = arrayList7;
            size = i5;
            context2 = null;
        }
        Bundle bundle3 = rs7Var.v;
        if (bundle3 != null) {
            ((Bundle) this.e).putAll(bundle3);
        }
        ((Notification.Builder) this.c).setShowWhen(rs7Var.k);
        ((Notification.Builder) this.c).setLocalOnly(rs7Var.t);
        ((Notification.Builder) this.c).setGroup(rs7Var.q);
        ((Notification.Builder) this.c).setSortKey(rs7Var.s);
        ((Notification.Builder) this.c).setGroupSummary(rs7Var.r);
        this.a = rs7Var.C;
        ((Notification.Builder) this.c).setCategory(rs7Var.u);
        ((Notification.Builder) this.c).setColor(rs7Var.w);
        ((Notification.Builder) this.c).setVisibility(rs7Var.x);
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
                    bc8 bc8Var = (bc8) obj2;
                    CharSequence charSequence = bc8Var.a;
                    String str2 = bc8Var.c;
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
            Bundle bundle4 = rs7Var.v;
            if (bundle4 == null) {
                bundle4 = new Bundle();
                rs7Var.v = bundle4;
            }
            Bundle bundle5 = bundle4.getBundle("android.car.EXTENSIONS");
            bundle5 = bundle5 == null ? new Bundle() : bundle5;
            Bundle bundle6 = new Bundle(bundle5);
            Bundle bundle7 = new Bundle();
            int i10 = 0;
            while (i10 < arrayList5.size()) {
                String num = Integer.toString(i10);
                gs7 gs7Var2 = (gs7) arrayList5.get(i10);
                Bundle bundle8 = new Bundle();
                IconCompat a3 = gs7Var2.a();
                Bundle bundle9 = gs7Var2.a;
                bundle8.putInt("icon", a3 != null ? a3.g() : 0);
                bundle8.putCharSequence("title", gs7Var2.h);
                bundle8.putParcelable("actionIntent", gs7Var2.i);
                Bundle bundle10 = new Bundle(bundle9);
                bundle10.putBoolean(str, gs7Var2.d);
                bundle8.putBundle("extras", bundle10);
                df9[] df9VarArr2 = gs7Var2.c;
                if (df9VarArr2 == null) {
                    arrayList = arrayList5;
                    i3 = i10;
                    bundleArr = null;
                } else {
                    bundleArr = new Bundle[df9VarArr2.length];
                    arrayList = arrayList5;
                    i3 = i10;
                    int i11 = 0;
                    while (i11 < df9VarArr2.length) {
                        df9 df9Var = df9VarArr2[i11];
                        int i12 = i11;
                        Bundle bundle11 = new Bundle();
                        df9Var.getClass();
                        df9[] df9VarArr3 = df9VarArr2;
                        String str3 = str;
                        bundle11.putString("resultKey", "extra_voice_reply");
                        bundle11.putCharSequence("label", df9Var.a);
                        bundle11.putCharSequenceArray("choices", null);
                        bundle11.putBoolean("allowFreeFormInput", true);
                        bundle11.putBundle("extras", df9Var.b);
                        HashSet hashSet = df9Var.c;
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
                        df9VarArr2 = df9VarArr3;
                        str = str3;
                    }
                }
                String str4 = str;
                bundle8.putParcelableArray("remoteInputs", bundleArr);
                bundle8.putBoolean("showsUserInterface", gs7Var2.e);
                bundle8.putInt("semanticAction", gs7Var2.f);
                bundle7.putBundle(num, bundle8);
                i10 = i3 + 1;
                arrayList5 = arrayList;
                str = str4;
            }
            bundle5.putBundle("invisible_actions", bundle7);
            bundle6.putBundle("invisible_actions", bundle7);
            Bundle bundle12 = rs7Var.v;
            Bundle bundle13 = bundle12;
            if (bundle12 == null) {
                Bundle bundle14 = new Bundle();
                rs7Var.v = bundle14;
                bundle13 = bundle14;
            }
            bundle13.putBundle("android.car.EXTENSIONS", bundle5);
            ((Bundle) this.e).putBundle("android.car.EXTENSIONS", bundle6);
        }
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 24) {
            ((Notification.Builder) this.c).setExtras(rs7Var.v);
            ii0.n((Notification.Builder) this.c);
        }
        if (i13 >= 26) {
            ku5.h((Notification.Builder) this.c);
            ku5.j((Notification.Builder) this.c);
            ku5.k((Notification.Builder) this.c, rs7Var.z);
            ku5.l((Notification.Builder) this.c, rs7Var.B);
            ku5.i((Notification.Builder) this.c, rs7Var.C ? 1 : 0);
            if (!TextUtils.isEmpty(rs7Var.y)) {
                bubbleMetadata = null;
                i = 0;
                ((Notification.Builder) this.c).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
                if (i13 >= 28) {
                    int size4 = arrayList4.size();
                    int i14 = i;
                    while (i14 < size4) {
                        Object obj4 = arrayList4.get(i14);
                        i14++;
                        bc8 bc8Var2 = (bc8) obj4;
                        Notification.Builder builder3 = (Notification.Builder) this.c;
                        bc8Var2.getClass();
                        so.a(builder3, so.G(bc8Var2));
                    }
                }
                i2 = Build.VERSION.SDK_INT;
                if (i2 >= 29) {
                    return;
                }
                ds.o((Notification.Builder) this.c, rs7Var.D);
                Notification.Builder builder4 = (Notification.Builder) this.c;
                ps7 ps7Var = rs7Var.E;
                if (ps7Var != null) {
                    if (i2 >= 30) {
                        bubbleMetadata2 = os7.a(ps7Var);
                    } else if (i2 == 29) {
                        bubbleMetadata2 = ns7.a(ps7Var);
                    }
                    ds.q(builder4, bubbleMetadata2);
                    ai6Var = rs7Var.A;
                    if (ai6Var == null) {
                        ds.u((Notification.Builder) this.c, ai6Var.b);
                        return;
                    }
                    return;
                }
                bubbleMetadata2 = bubbleMetadata;
                ds.q(builder4, bubbleMetadata2);
                ai6Var = rs7Var.A;
                if (ai6Var == null) {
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

    @Override // zmd
    public final ArrayList a(du5 du5Var) {
        Bitmap createBitmap;
        if (((myd) this.e) == null) {
            zzb();
        }
        if (((myd) this.e) == null) {
            throw new qk7("Waiting for the image labeling module to be downloaded. Please wait.", 14);
        }
        Bitmap bitmap = du5Var.a;
        v2f.h(bitmap);
        int i = du5Var.d;
        int i2 = du5Var.b;
        int i3 = du5Var.c;
        if (i == 0) {
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3);
        } else {
            Matrix matrix = new Matrix();
            matrix.postRotate(i);
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3, matrix, true);
        }
        try {
            myd mydVar = (myd) this.e;
            v2f.h(mydVar);
            zv7 zv7Var = new zv7(createBitmap);
            Parcel R = mydVar.R();
            int i4 = fsd.a;
            R.writeStrongBinder(zv7Var);
            R.writeInt(1);
            int r = w4f.r(R, 20293);
            w4f.q(R, 2, 4);
            R.writeInt(-1);
            w4f.s(R, r);
            Parcel T = mydVar.T(R, 1);
            lne[] lneVarArr = (lne[]) T.createTypedArray(lne.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            for (lne lneVar : lneVarArr) {
                arrayList.add(new cq5(lneVar.c, lneVar.d, lneVar.b, lneVar.a));
            }
            return arrayList;
        } catch (RemoteException e) {
            throw new qk7("Failed to run legacy image labeler.", e);
        }
    }

    @Override // zmd
    public final void zzb() {
        hhe p4eVar;
        String str = (String) this.d;
        Context context = (Context) this.b;
        Log.d("LegacyLabelDelegate", "Try to load legacy label module.");
        if (((myd) this.e) == null) {
            try {
                IBinder b = xu3.c(context, xu3.b, str).b("com.google.android.gms.vision.label.ChimeraNativeImageLabelerCreator");
                int i = x9e.b;
                if (b == null) {
                    p4eVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator");
                    p4eVar = queryLocalInterface instanceof hhe ? (hhe) queryLocalInterface : new p4e(b, "com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator", (byte) 7);
                }
                myd Z = ((p4e) p4eVar).Z(new zv7(context), (yxe) this.c);
                this.e = Z;
                if (Z != null || this.a) {
                    return;
                }
                Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                xy7.a(context);
                this.a = true;
            } catch (RemoteException e) {
                throw new qk7("Failed to create legacy image labeler.", e);
            } catch (uu3 e2) {
                if (str.equals("com.google.android.gms.vision.dynamite")) {
                    throw new qk7("Failed to load deprecated vision dynamite module.", e2);
                }
                if (this.a) {
                    return;
                }
                Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                xy7.a(context);
                this.a = true;
            }
        }
    }

    @Override // zmd
    public final void zzc() {
        myd mydVar = (myd) this.e;
        if (mydVar != null) {
            try {
                mydVar.V(mydVar.R(), 2);
            } catch (RemoteException e) {
                Log.e("LegacyLabelDelegate", "Failed to release legacy image labeler.", e);
            }
            this.e = null;
        }
    }

    public o41(Context context, fq5 fq5Var) {
        this.b = context;
        Locale.getDefault().getLanguage().equals(Locale.ENGLISH.getLanguage());
        this.c = new yxe(1, -1, fq5Var.a, 1);
        t35.b.getClass();
        this.d = m45.a(context) >= 200400000 ? "com.google.android.gms.vision.ica" : "com.google.android.gms.vision.dynamite";
    }

    public o41(fa4 fa4Var, dr4 dr4Var, syb sybVar, mpf mpfVar, boolean z) {
        this.b = fa4Var;
        this.c = dr4Var;
        this.d = sybVar;
        this.e = mpfVar;
        this.a = z;
    }
}
