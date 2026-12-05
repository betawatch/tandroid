// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.IOException;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class sz6 extends yd9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public final /* synthetic */ tz6 r;

    public sz6(tz6 tz6Var) {
        this.r = tz6Var;
        Context context = tz6Var.n;
        this.d = LayoutInflater.from(context);
        this.e = z1f.d(context, R.attr.mediaRouteDefaultIconDrawable);
        this.f = z1f.d(context, R.attr.mediaRouteTvIconDrawable);
        this.h = z1f.d(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.n = z1f.d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        D();
    }

    public final void D() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        tz6 tz6Var = this.r;
        arrayList.add(new qz6(tz6Var.n.getString(R.string.mr_chooser_title)));
        ArrayList arrayList2 = tz6Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(new qz6((r07) obj));
        }
        f();
    }

    @Override // yd9
    public final int b() {
        return this.c.size();
    }

    @Override // yd9
    public final int d(int i) {
        return ((qz6) this.c.get(i)).b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
    
        if (r1 != null) goto L25;
     */
    @Override // yd9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ue9 ue9Var, int i) {
        Drawable createFromStream;
        int d = d(i);
        qz6 qz6Var = (qz6) this.c.get(i);
        byte b = 1;
        if (d == 1) {
            ((pz6) ue9Var).v.setText(qz6Var.a.toString());
            return;
        }
        if (d != 2) {
            Log.w("RecyclerAdapter", "Cannot bind item to ViewHolder because of wrong view type");
            return;
        }
        rz6 rz6Var = (rz6) ue9Var;
        r07 r07Var = (r07) qz6Var.a;
        View view = rz6Var.v;
        view.setVisibility(0);
        rz6Var.x.setVisibility(4);
        view.setOnClickListener(new xe3(rz6Var, r07Var, b));
        rz6Var.y.setText(r07Var.d);
        ImageView imageView = rz6Var.w;
        sz6 sz6Var = rz6Var.z;
        Uri uri = r07Var.f;
        if (uri != null) {
            try {
                createFromStream = Drawable.createFromStream(sz6Var.r.n.getContentResolver().openInputStream(uri), null);
            } catch (IOException e) {
                Log.w("RecyclerAdapter", "Failed to load " + uri, e);
            }
        }
        int i2 = r07Var.n;
        createFromStream = i2 != 1 ? i2 != 2 ? r07Var.e() ? sz6Var.n : sz6Var.e : sz6Var.h : sz6Var.f;
        imageView.setImageDrawable(createFromStream);
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i == 2) {
                return new rz6(this, layoutInflater.inflate(R.layout.mr_picker_route_item, viewGroup, false));
            }
            xob.b();
            return null;
        }
        View inflate = layoutInflater.inflate(R.layout.mr_picker_header_item, viewGroup, false);
        pz6 pz6Var = new pz6(inflate);
        pz6Var.v = (TextView) inflate.findViewById(R.id.mr_picker_header_name);
        return pz6Var;
    }
}
