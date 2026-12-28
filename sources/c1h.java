// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class c1h extends AsyncTask {
    public static final el6 c = new el6("FetchBitmapTask", null);
    public final yjh a;
    public final un2 b;

    public c1h(Context context, int i, int i2, un2 un2Var) {
        yjh yjhVar;
        this.b = un2Var;
        Context applicationContext = context.getApplicationContext();
        d8g d8gVar = new d8g(this);
        el6 el6Var = c9g.a;
        try {
            x9g b = c9g.b(applicationContext.getApplicationContext());
            oz7 oz7Var = new oz7(applicationContext.getApplicationContext());
            Parcel T = b.T(b.R(), 8);
            int readInt = T.readInt();
            T.recycle();
            yjhVar = readInt >= 233700000 ? b.d0(oz7Var, new oz7(this), d8gVar, i, i2) : b.c0(new oz7(this), d8gVar, i, i2);
        } catch (RemoteException | nn7 e) {
            c9g.a.a(e, "Unable to call %s on %s.", "newFetchBitmapTaskImpl", x9g.class.getSimpleName());
            yjhVar = null;
        }
        this.a = yjhVar;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        Uri uri;
        yjh yjhVar;
        Uri[] uriArr = (Uri[]) objArr;
        if (uriArr.length == 1 && (uri = uriArr[0]) != null && (yjhVar = this.a) != null) {
            try {
                f8h f8hVar = (f8h) yjhVar;
                Parcel R = f8hVar.R();
                pig.c(R, uri);
                Parcel T = f8hVar.T(R, 1);
                Bitmap bitmap = (Bitmap) pig.a(T, Bitmap.CREATOR);
                T.recycle();
                return bitmap;
            } catch (RemoteException e) {
                c.a(e, "Unable to call %s on %s.", "doFetch", yjh.class.getSimpleName());
            }
        }
        return null;
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        un2 un2Var = this.b;
        if (un2Var != null) {
            j7g j7gVar = (j7g) un2Var.f;
            if (j7gVar != null) {
                j7gVar.l(bitmap);
            }
            un2Var.e = null;
        }
    }
}
