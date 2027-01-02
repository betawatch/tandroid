// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class dch extends AsyncTask {
    public static final dg6 c = new dg6("FetchBitmapTask", null);
    public final zuh a;
    public final ll2 b;

    public dch(Context context, int i, int i2, ll2 ll2Var) {
        zuh zuhVar;
        this.b = ll2Var;
        Context applicationContext = context.getApplicationContext();
        gjg gjgVar = new gjg(this);
        dg6 dg6Var = fkg.a;
        try {
            alg b = fkg.b(applicationContext.getApplicationContext());
            xt7 xt7Var = new xt7(applicationContext.getApplicationContext());
            Parcel T = b.T(b.R(), 8);
            int readInt = T.readInt();
            T.recycle();
            zuhVar = readInt >= 233700000 ? b.d0(xt7Var, new xt7(this), gjgVar, i, i2) : b.c0(new xt7(this), gjgVar, i, i2);
        } catch (RemoteException | xh7 e) {
            fkg.a.a(e, "Unable to call %s on %s.", "newFetchBitmapTaskImpl", alg.class.getSimpleName());
            zuhVar = null;
        }
        this.a = zuhVar;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        Uri uri;
        zuh zuhVar;
        Uri[] uriArr = (Uri[]) objArr;
        if (uriArr.length == 1 && (uri = uriArr[0]) != null && (zuhVar = this.a) != null) {
            try {
                gjh gjhVar = (gjh) zuhVar;
                Parcel R = gjhVar.R();
                rtg.c(R, uri);
                Parcel T = gjhVar.T(R, 1);
                Bitmap bitmap = (Bitmap) rtg.a(T, Bitmap.CREATOR);
                T.recycle();
                return bitmap;
            } catch (RemoteException e) {
                c.a(e, "Unable to call %s on %s.", "doFetch", zuh.class.getSimpleName());
            }
        }
        return null;
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        ll2 ll2Var = this.b;
        if (ll2Var != null) {
            nig nigVar = (nig) ll2Var.f;
            if (nigVar != null) {
                nigVar.d(bitmap);
            }
            ll2Var.e = null;
        }
    }
}
