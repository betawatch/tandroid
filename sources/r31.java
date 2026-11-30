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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class r31 implements vkd {
    public static final w11 f = new w11();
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
    public r31(yq7 yq7Var) {
        Notification.Builder builder;
        String str;
        int i;
        Notification.BubbleMetadata bubbleMetadata;
        int i2;
        Notification.BubbleMetadata bubbleMetadata2;
        ig6 ig6Var;
        Bundle[] bundleArr;
        ArrayList arrayList;
        int i3;
        ArrayList arrayList2;
        this.e = new Bundle();
        this.d = yq7Var;
        Context context = yq7Var.a;
        ArrayList arrayList3 = yq7Var.G;
        ArrayList arrayList4 = yq7Var.c;
        ArrayList arrayList5 = yq7Var.d;
        this.b = context;
        if (Build.VERSION.SDK_INT >= 26) {
            builder = ss5.a(context, yq7Var.y);
            this.c = builder;
        } else {
            builder = new Notification.Builder(context);
            this.c = builder;
        }
        Notification notification = yq7Var.F;
        Context context2 = null;
        builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(yq7Var.e).setContentText(yq7Var.f).setContentInfo(null).setContentIntent(yq7Var.g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(yq7Var.i).setProgress(yq7Var.n, yq7Var.o, yq7Var.p);
        IconCompat iconCompat = yq7Var.h;
        builder.setLargeIcon(iconCompat == null ? null : fue.a(iconCompat, context));
        builder.setSubText(yq7Var.m).setUsesChronometer(false).setPriority(yq7Var.j);
        ArrayList arrayList6 = yq7Var.b;
        int size = arrayList6.size();
        int i4 = 0;
        while (true) {
            str = "android.support.allowGeneratedReplies";
            if (i4 >= size) {
                break;
            }
            Object obj = arrayList6.get(i4);
            i4++;
            nq7 nq7Var = (nq7) obj;
            IconCompat a = nq7Var.a();
            byte b = nq7Var.f;
            boolean z = nq7Var.d;
            Bundle bundle = nq7Var.a;
            ArrayList arrayList7 = arrayList6;
            int i5 = size;
            Notification.Action.Builder builder2 = new Notification.Action.Builder(a != null ? fue.a(a, context2) : context2, nq7Var.h, nq7Var.i);
            id9[] id9VarArr = nq7Var.c;
            if (id9VarArr != null) {
                RemoteInput[] a2 = id9.a(id9VarArr);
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
                lh0.l(builder2, z);
            }
            bundle2.putInt("android.support.action.semanticAction", b);
            if (i7 >= 28) {
                go.A(builder2, b);
            }
            if (i7 >= 29) {
                rr.r(builder2);
            }
            if (i7 >= 31) {
                yz.t(builder2);
            }
            bundle2.putBoolean("android.support.action.showsUserInterface", nq7Var.e);
            builder2.addExtras(bundle2);
            ((Notification.Builder) this.c).addAction(builder2.build());
            arrayList6 = arrayList7;
            size = i5;
            context2 = null;
        }
        Bundle bundle3 = yq7Var.v;
        if (bundle3 != null) {
            ((Bundle) this.e).putAll(bundle3);
        }
        ((Notification.Builder) this.c).setShowWhen(yq7Var.k);
        ((Notification.Builder) this.c).setLocalOnly(yq7Var.t);
        ((Notification.Builder) this.c).setGroup(yq7Var.q);
        ((Notification.Builder) this.c).setSortKey(yq7Var.s);
        ((Notification.Builder) this.c).setGroupSummary(yq7Var.r);
        this.a = yq7Var.C;
        ((Notification.Builder) this.c).setCategory(yq7Var.u);
        ((Notification.Builder) this.c).setColor(yq7Var.w);
        ((Notification.Builder) this.c).setVisibility(yq7Var.x);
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
                    ga8 ga8Var = (ga8) obj2;
                    CharSequence charSequence = ga8Var.a;
                    String str2 = ga8Var.c;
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
                    rs rsVar = new rs(arrayList3.size() + arrayList2.size());
                    rsVar.addAll(arrayList2);
                    rsVar.addAll(arrayList3);
                    arrayList3 = new ArrayList(rsVar);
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
            Bundle bundle4 = yq7Var.v;
            if (bundle4 == null) {
                bundle4 = new Bundle();
                yq7Var.v = bundle4;
            }
            Bundle bundle5 = bundle4.getBundle("android.car.EXTENSIONS");
            bundle5 = bundle5 == null ? new Bundle() : bundle5;
            Bundle bundle6 = new Bundle(bundle5);
            Bundle bundle7 = new Bundle();
            int i10 = 0;
            while (i10 < arrayList5.size()) {
                String num = Integer.toString(i10);
                nq7 nq7Var2 = (nq7) arrayList5.get(i10);
                Bundle bundle8 = new Bundle();
                IconCompat a3 = nq7Var2.a();
                Bundle bundle9 = nq7Var2.a;
                bundle8.putInt("icon", a3 != null ? a3.g() : 0);
                bundle8.putCharSequence("title", nq7Var2.h);
                bundle8.putParcelable("actionIntent", nq7Var2.i);
                Bundle bundle10 = new Bundle(bundle9);
                bundle10.putBoolean(str, nq7Var2.d);
                bundle8.putBundle("extras", bundle10);
                id9[] id9VarArr2 = nq7Var2.c;
                if (id9VarArr2 == null) {
                    arrayList = arrayList5;
                    i3 = i10;
                    bundleArr = null;
                } else {
                    bundleArr = new Bundle[id9VarArr2.length];
                    arrayList = arrayList5;
                    i3 = i10;
                    int i11 = 0;
                    while (i11 < id9VarArr2.length) {
                        id9 id9Var = id9VarArr2[i11];
                        int i12 = i11;
                        Bundle bundle11 = new Bundle();
                        id9Var.getClass();
                        id9[] id9VarArr3 = id9VarArr2;
                        String str3 = str;
                        bundle11.putString("resultKey", "extra_voice_reply");
                        bundle11.putCharSequence("label", id9Var.a);
                        bundle11.putCharSequenceArray("choices", null);
                        bundle11.putBoolean("allowFreeFormInput", true);
                        bundle11.putBundle("extras", id9Var.b);
                        HashSet hashSet = id9Var.c;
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
                        id9VarArr2 = id9VarArr3;
                        str = str3;
                    }
                }
                String str4 = str;
                bundle8.putParcelableArray("remoteInputs", bundleArr);
                bundle8.putBoolean("showsUserInterface", nq7Var2.e);
                bundle8.putInt("semanticAction", nq7Var2.f);
                bundle7.putBundle(num, bundle8);
                i10 = i3 + 1;
                arrayList5 = arrayList;
                str = str4;
            }
            bundle5.putBundle("invisible_actions", bundle7);
            bundle6.putBundle("invisible_actions", bundle7);
            Bundle bundle12 = yq7Var.v;
            Bundle bundle13 = bundle12;
            if (bundle12 == null) {
                Bundle bundle14 = new Bundle();
                yq7Var.v = bundle14;
                bundle13 = bundle14;
            }
            bundle13.putBundle("android.car.EXTENSIONS", bundle5);
            ((Bundle) this.e).putBundle("android.car.EXTENSIONS", bundle6);
        }
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 24) {
            ((Notification.Builder) this.c).setExtras(yq7Var.v);
            lh0.m((Notification.Builder) this.c);
        }
        if (i13 >= 26) {
            ss5.h((Notification.Builder) this.c);
            ss5.j((Notification.Builder) this.c);
            ss5.k((Notification.Builder) this.c, yq7Var.z);
            ss5.l((Notification.Builder) this.c, yq7Var.B);
            ss5.i((Notification.Builder) this.c, yq7Var.C ? 1 : 0);
            if (!TextUtils.isEmpty(yq7Var.y)) {
                bubbleMetadata = null;
                i = 0;
                ((Notification.Builder) this.c).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
                if (i13 >= 28) {
                    int size4 = arrayList4.size();
                    int i14 = i;
                    while (i14 < size4) {
                        Object obj4 = arrayList4.get(i14);
                        i14++;
                        ga8 ga8Var2 = (ga8) obj4;
                        Notification.Builder builder3 = (Notification.Builder) this.c;
                        ga8Var2.getClass();
                        go.a(builder3, go.G(ga8Var2));
                    }
                }
                i2 = Build.VERSION.SDK_INT;
                if (i2 >= 29) {
                    return;
                }
                rr.o((Notification.Builder) this.c, yq7Var.D);
                Notification.Builder builder4 = (Notification.Builder) this.c;
                wq7 wq7Var = yq7Var.E;
                if (wq7Var != null) {
                    if (i2 >= 30) {
                        bubbleMetadata2 = vq7.a(wq7Var);
                    } else if (i2 == 29) {
                        bubbleMetadata2 = uq7.a(wq7Var);
                    }
                    rr.q(builder4, bubbleMetadata2);
                    ig6Var = yq7Var.A;
                    if (ig6Var == null) {
                        rr.u((Notification.Builder) this.c, ig6Var.b);
                        return;
                    }
                    return;
                }
                bubbleMetadata2 = bubbleMetadata;
                rr.q(builder4, bubbleMetadata2);
                ig6Var = yq7Var.A;
                if (ig6Var == null) {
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

    @Override // vkd
    public final ArrayList a(ms5 ms5Var) {
        Bitmap createBitmap;
        if (((iwd) this.e) == null) {
            zzb();
        }
        if (((iwd) this.e) == null) {
            throw new vi7("Waiting for the image labeling module to be downloaded. Please wait.", 14);
        }
        Bitmap bitmap = ms5Var.a;
        r0f.h(bitmap);
        int i = ms5Var.d;
        int i2 = ms5Var.b;
        int i3 = ms5Var.c;
        if (i == 0) {
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3);
        } else {
            Matrix matrix = new Matrix();
            matrix.postRotate(i);
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3, matrix, true);
        }
        try {
            iwd iwdVar = (iwd) this.e;
            r0f.h(iwdVar);
            eu7 eu7Var = new eu7(createBitmap);
            Parcel R = iwdVar.R();
            int i4 = bqd.a;
            R.writeStrongBinder(eu7Var);
            R.writeInt(1);
            int r = u2f.r(R, 20293);
            u2f.q(R, 2, 4);
            R.writeInt(-1);
            u2f.s(R, r);
            Parcel T = iwdVar.T(R, 1);
            jle[] jleVarArr = (jle[]) T.createTypedArray(jle.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            for (jle jleVar : jleVarArr) {
                arrayList.add(new lo5(jleVar.c, jleVar.d, jleVar.b, jleVar.a));
            }
            return arrayList;
        } catch (RemoteException e) {
            throw new vi7("Failed to run legacy image labeler.", e);
        }
    }

    @Override // vkd
    public final void zzb() {
        ffe m2eVar;
        String str = (String) this.d;
        Context context = (Context) this.b;
        Log.d("LegacyLabelDelegate", "Try to load legacy label module.");
        if (((iwd) this.e) == null) {
            try {
                IBinder b = jt3.c(context, jt3.b, str).b("com.google.android.gms.vision.label.ChimeraNativeImageLabelerCreator");
                int i = u7e.b;
                if (b == null) {
                    m2eVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator");
                    m2eVar = queryLocalInterface instanceof ffe ? (ffe) queryLocalInterface : new m2e(b, "com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator", (byte) 7);
                }
                iwd Z = ((m2e) m2eVar).Z(new eu7(context), (xve) this.c);
                this.e = Z;
                if (Z != null || this.a) {
                    return;
                }
                Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                cx7.a(context);
                this.a = true;
            } catch (RemoteException e) {
                throw new vi7("Failed to create legacy image labeler.", e);
            } catch (gt3 e2) {
                if (str.equals("com.google.android.gms.vision.dynamite")) {
                    throw new vi7("Failed to load deprecated vision dynamite module.", e2);
                }
                if (this.a) {
                    return;
                }
                Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                cx7.a(context);
                this.a = true;
            }
        }
    }

    @Override // vkd
    public final void zzc() {
        iwd iwdVar = (iwd) this.e;
        if (iwdVar != null) {
            try {
                iwdVar.V(iwdVar.R(), 2);
            } catch (RemoteException e) {
                Log.e("LegacyLabelDelegate", "Failed to release legacy image labeler.", e);
            }
            this.e = null;
        }
    }

    public r31(Context context, oo5 oo5Var) {
        this.b = context;
        Locale.getDefault().getLanguage().equals(Locale.ENGLISH.getLanguage());
        this.c = new xve(1, -1, oo5Var.a, 1);
        a25.b.getClass();
        this.d = u25.a(context) >= 200400000 ? "com.google.android.gms.vision.ica" : "com.google.android.gms.vision.dynamite";
    }

    public r31(p84 p84Var, np4 np4Var, rwb rwbVar, jnf jnfVar, boolean z) {
        this.b = p84Var;
        this.c = np4Var;
        this.d = rwbVar;
        this.e = jnfVar;
        this.a = z;
    }
}
