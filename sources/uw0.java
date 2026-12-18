// default package

import android.app.DownloadManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import android.view.View;
import android.webkit.URLUtil;
import android.webkit.WebView;
import java.net.URLDecoder;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class uw0 implements View.OnLongClickListener {
    public final /* synthetic */ ix0 a;

    public uw0(ix0 ix0Var) {
        this.a = ix0Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        WebView.HitTestResult hitTestResult = this.a.getHitTestResult();
        final byte b = 0;
        final byte b2 = 1;
        if (hitTestResult.getType() == 7) {
            final String extra = hitTestResult.getExtra();
            cm.f3(new Runnable(this) { // from class: sw0
                public final /* synthetic */ uw0 b;

                {
                    this.b = this;
                }

                /* JADX WARN: Can't wrap try/catch for region: R(8:22|23|24|(4:28|30|31|32)|37|30|31|32) */
                /* JADX WARN: Code restructure failed: missing block: B:35:0x00ae, code lost:
                
                    r4 = e;
                 */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void run() {
                    String str;
                    String str2;
                    Uri parse;
                    String str3;
                    String str4;
                    byte b3 = b;
                    final String str5 = extra;
                    final uw0 uw0Var = this.b;
                    final byte b4 = 0;
                    final byte b5 = 1;
                    switch (b3) {
                        case 0:
                            ix0 ix0Var = uw0Var.a;
                            jz0 i = le9.i(1, null, ix0Var.getContext(), false);
                            try {
                                parse = Uri.parse(str5);
                            } catch (Exception e) {
                                try {
                                    pj4.g(e, false);
                                } catch (Exception e2) {
                                    e = e2;
                                    str = str5;
                                    pj4.g(e, true);
                                    str2 = str;
                                    i.T = true;
                                    i.R = str2;
                                    i.S = false;
                                    CharSequence[] charSequenceArr = {on6.M0(2131747398, null), on6.M0(2131747400, null), on6.M0(2131751726, null)};
                                    DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: tw0
                                        @Override // android.content.DialogInterface.OnClickListener
                                        public final void onClick(DialogInterface dialogInterface, int i2) {
                                            byte b6 = b5;
                                            String str6 = str5;
                                            uw0 uw0Var2 = uw0Var;
                                            switch (b6) {
                                                case 0:
                                                    ix0 ix0Var2 = uw0Var2.a;
                                                    if (i2 != 0) {
                                                        if (i2 != 1) {
                                                            if (i2 == 2) {
                                                                cm.g(str6);
                                                                nx0 nx0Var = ix0Var2.U;
                                                                if (nx0Var != null) {
                                                                    new d51(nx0Var, nx0Var.e).k(false).k(true);
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            try {
                                                                String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                                if (guessFileName == null) {
                                                                    guessFileName = "image.png";
                                                                }
                                                                DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                                request.setMimeType("image/*");
                                                                request.setDescription(on6.M0(2131742347, null));
                                                                request.setNotificationVisibility(1);
                                                                request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                                DownloadManager downloadManager = (DownloadManager) ix0Var2.getContext().getSystemService("download");
                                                                if (downloadManager != null) {
                                                                    downloadManager.enqueue(request);
                                                                }
                                                                nx0 nx0Var2 = ix0Var2.U;
                                                                if (nx0Var2 != null) {
                                                                    new d51(nx0Var2, nx0Var2.e).Q(R.raw.ic_download, 36, cm.V2(on6.a0(null, null, 2131742346, guessFileName))).k(true);
                                                                    break;
                                                                }
                                                            } catch (Exception e3) {
                                                                pj4.g(e3, true);
                                                                return;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent.putExtra("create_new_tab", true);
                                                            intent.putExtra("com.android.browser.application_id", ix0Var2.getContext().getPackageName());
                                                            ix0Var2.getContext().startActivity(intent);
                                                            break;
                                                        } catch (Exception e4) {
                                                            pj4.g(e4, true);
                                                            ix0Var2.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    ix0 ix0Var3 = uw0Var2.a;
                                                    if (i2 != 0) {
                                                        if (i2 != 1) {
                                                            if (i2 == 2) {
                                                                cm.g(str6);
                                                                nx0 nx0Var3 = ix0Var3.U;
                                                                if (nx0Var3 != null) {
                                                                    new d51(nx0Var3, nx0Var3.e).k(false).k(true);
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            try {
                                                                Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                                intent2.putExtra("create_new_tab", true);
                                                                intent2.putExtra("com.android.browser.application_id", ix0Var3.getContext().getPackageName());
                                                                ix0Var3.getContext().startActivity(intent2);
                                                                break;
                                                            } catch (Exception e5) {
                                                                pj4.g(e5, true);
                                                                ix0Var3.loadUrl(str6);
                                                                return;
                                                            }
                                                        }
                                                    } else {
                                                        ix0Var3.loadUrl(str6);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    };
                                    i.O = charSequenceArr;
                                    i.N = onClickListener;
                                    i.show();
                                    ix0Var.J = i;
                                    return;
                                }
                            }
                            if (parse != null && !parse.getScheme().equalsIgnoreCase("data")) {
                                str = l21.x(parse, null, null, l21.a(parse.getHost()), null);
                                str2 = URLDecoder.decode(str.replaceAll("\\+", "%2b"), "UTF-8");
                                i.T = true;
                                i.R = str2;
                                i.S = false;
                                CharSequence[] charSequenceArr2 = {on6.M0(2131747398, null), on6.M0(2131747400, null), on6.M0(2131751726, null)};
                                DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: tw0
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i2) {
                                        byte b6 = b5;
                                        String str6 = str5;
                                        uw0 uw0Var2 = uw0Var;
                                        switch (b6) {
                                            case 0:
                                                ix0 ix0Var2 = uw0Var2.a;
                                                if (i2 != 0) {
                                                    if (i2 != 1) {
                                                        if (i2 == 2) {
                                                            cm.g(str6);
                                                            nx0 nx0Var = ix0Var2.U;
                                                            if (nx0Var != null) {
                                                                new d51(nx0Var, nx0Var.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                            if (guessFileName == null) {
                                                                guessFileName = "image.png";
                                                            }
                                                            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                            request.setMimeType("image/*");
                                                            request.setDescription(on6.M0(2131742347, null));
                                                            request.setNotificationVisibility(1);
                                                            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                            DownloadManager downloadManager = (DownloadManager) ix0Var2.getContext().getSystemService("download");
                                                            if (downloadManager != null) {
                                                                downloadManager.enqueue(request);
                                                            }
                                                            nx0 nx0Var2 = ix0Var2.U;
                                                            if (nx0Var2 != null) {
                                                                new d51(nx0Var2, nx0Var2.e).Q(R.raw.ic_download, 36, cm.V2(on6.a0(null, null, 2131742346, guessFileName))).k(true);
                                                                break;
                                                            }
                                                        } catch (Exception e3) {
                                                            pj4.g(e3, true);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent.putExtra("create_new_tab", true);
                                                        intent.putExtra("com.android.browser.application_id", ix0Var2.getContext().getPackageName());
                                                        ix0Var2.getContext().startActivity(intent);
                                                        break;
                                                    } catch (Exception e4) {
                                                        pj4.g(e4, true);
                                                        ix0Var2.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                                break;
                                            default:
                                                ix0 ix0Var3 = uw0Var2.a;
                                                if (i2 != 0) {
                                                    if (i2 != 1) {
                                                        if (i2 == 2) {
                                                            cm.g(str6);
                                                            nx0 nx0Var3 = ix0Var3.U;
                                                            if (nx0Var3 != null) {
                                                                new d51(nx0Var3, nx0Var3.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent2.putExtra("create_new_tab", true);
                                                            intent2.putExtra("com.android.browser.application_id", ix0Var3.getContext().getPackageName());
                                                            ix0Var3.getContext().startActivity(intent2);
                                                            break;
                                                        } catch (Exception e5) {
                                                            pj4.g(e5, true);
                                                            ix0Var3.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    ix0Var3.loadUrl(str6);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                i.O = charSequenceArr2;
                                i.N = onClickListener2;
                                i.show();
                                ix0Var.J = i;
                            }
                            str = str5;
                            str2 = URLDecoder.decode(str.replaceAll("\\+", "%2b"), "UTF-8");
                            i.T = true;
                            i.R = str2;
                            i.S = false;
                            CharSequence[] charSequenceArr22 = {on6.M0(2131747398, null), on6.M0(2131747400, null), on6.M0(2131751726, null)};
                            DialogInterface.OnClickListener onClickListener22 = new DialogInterface.OnClickListener() { // from class: tw0
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i2) {
                                    byte b6 = b5;
                                    String str6 = str5;
                                    uw0 uw0Var2 = uw0Var;
                                    switch (b6) {
                                        case 0:
                                            ix0 ix0Var2 = uw0Var2.a;
                                            if (i2 != 0) {
                                                if (i2 != 1) {
                                                    if (i2 == 2) {
                                                        cm.g(str6);
                                                        nx0 nx0Var = ix0Var2.U;
                                                        if (nx0Var != null) {
                                                            new d51(nx0Var, nx0Var.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                        if (guessFileName == null) {
                                                            guessFileName = "image.png";
                                                        }
                                                        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                        request.setMimeType("image/*");
                                                        request.setDescription(on6.M0(2131742347, null));
                                                        request.setNotificationVisibility(1);
                                                        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                        DownloadManager downloadManager = (DownloadManager) ix0Var2.getContext().getSystemService("download");
                                                        if (downloadManager != null) {
                                                            downloadManager.enqueue(request);
                                                        }
                                                        nx0 nx0Var2 = ix0Var2.U;
                                                        if (nx0Var2 != null) {
                                                            new d51(nx0Var2, nx0Var2.e).Q(R.raw.ic_download, 36, cm.V2(on6.a0(null, null, 2131742346, guessFileName))).k(true);
                                                            break;
                                                        }
                                                    } catch (Exception e3) {
                                                        pj4.g(e3, true);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent.putExtra("create_new_tab", true);
                                                    intent.putExtra("com.android.browser.application_id", ix0Var2.getContext().getPackageName());
                                                    ix0Var2.getContext().startActivity(intent);
                                                    break;
                                                } catch (Exception e4) {
                                                    pj4.g(e4, true);
                                                    ix0Var2.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                            break;
                                        default:
                                            ix0 ix0Var3 = uw0Var2.a;
                                            if (i2 != 0) {
                                                if (i2 != 1) {
                                                    if (i2 == 2) {
                                                        cm.g(str6);
                                                        nx0 nx0Var3 = ix0Var3.U;
                                                        if (nx0Var3 != null) {
                                                            new d51(nx0Var3, nx0Var3.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent2.putExtra("create_new_tab", true);
                                                        intent2.putExtra("com.android.browser.application_id", ix0Var3.getContext().getPackageName());
                                                        ix0Var3.getContext().startActivity(intent2);
                                                        break;
                                                    } catch (Exception e5) {
                                                        pj4.g(e5, true);
                                                        ix0Var3.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                ix0Var3.loadUrl(str6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            i.O = charSequenceArr22;
                            i.N = onClickListener22;
                            i.show();
                            ix0Var.J = i;
                            break;
                        default:
                            ix0 ix0Var2 = uw0Var.a;
                            jz0 i2 = le9.i(1, null, ix0Var2.getContext(), false);
                            try {
                                Uri parse2 = Uri.parse(str5);
                                str3 = l21.x(parse2, null, null, l21.a(parse2.getHost()), null);
                            } catch (Exception e3) {
                                try {
                                    pj4.g(e3, false);
                                    str3 = str5;
                                } catch (Exception e4) {
                                    e = e4;
                                    str3 = str5;
                                    pj4.g(e, true);
                                    str4 = str3;
                                    i2.T = true;
                                    i2.R = str4;
                                    i2.S = false;
                                    CharSequence[] charSequenceArr3 = {on6.M0(2131747400, null), on6.M0(2131754934, null), on6.M0(2131751721, null)};
                                    DialogInterface.OnClickListener onClickListener3 = new DialogInterface.OnClickListener() { // from class: tw0
                                        @Override // android.content.DialogInterface.OnClickListener
                                        public final void onClick(DialogInterface dialogInterface, int i22) {
                                            byte b6 = b4;
                                            String str6 = str5;
                                            uw0 uw0Var2 = uw0Var;
                                            switch (b6) {
                                                case 0:
                                                    ix0 ix0Var22 = uw0Var2.a;
                                                    if (i22 != 0) {
                                                        if (i22 != 1) {
                                                            if (i22 == 2) {
                                                                cm.g(str6);
                                                                nx0 nx0Var = ix0Var22.U;
                                                                if (nx0Var != null) {
                                                                    new d51(nx0Var, nx0Var.e).k(false).k(true);
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            try {
                                                                String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                                if (guessFileName == null) {
                                                                    guessFileName = "image.png";
                                                                }
                                                                DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                                request.setMimeType("image/*");
                                                                request.setDescription(on6.M0(2131742347, null));
                                                                request.setNotificationVisibility(1);
                                                                request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                                DownloadManager downloadManager = (DownloadManager) ix0Var22.getContext().getSystemService("download");
                                                                if (downloadManager != null) {
                                                                    downloadManager.enqueue(request);
                                                                }
                                                                nx0 nx0Var2 = ix0Var22.U;
                                                                if (nx0Var2 != null) {
                                                                    new d51(nx0Var2, nx0Var2.e).Q(R.raw.ic_download, 36, cm.V2(on6.a0(null, null, 2131742346, guessFileName))).k(true);
                                                                    break;
                                                                }
                                                            } catch (Exception e32) {
                                                                pj4.g(e32, true);
                                                                return;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent.putExtra("create_new_tab", true);
                                                            intent.putExtra("com.android.browser.application_id", ix0Var22.getContext().getPackageName());
                                                            ix0Var22.getContext().startActivity(intent);
                                                            break;
                                                        } catch (Exception e42) {
                                                            pj4.g(e42, true);
                                                            ix0Var22.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    ix0 ix0Var3 = uw0Var2.a;
                                                    if (i22 != 0) {
                                                        if (i22 != 1) {
                                                            if (i22 == 2) {
                                                                cm.g(str6);
                                                                nx0 nx0Var3 = ix0Var3.U;
                                                                if (nx0Var3 != null) {
                                                                    new d51(nx0Var3, nx0Var3.e).k(false).k(true);
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            try {
                                                                Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                                intent2.putExtra("create_new_tab", true);
                                                                intent2.putExtra("com.android.browser.application_id", ix0Var3.getContext().getPackageName());
                                                                ix0Var3.getContext().startActivity(intent2);
                                                                break;
                                                            } catch (Exception e5) {
                                                                pj4.g(e5, true);
                                                                ix0Var3.loadUrl(str6);
                                                                return;
                                                            }
                                                        }
                                                    } else {
                                                        ix0Var3.loadUrl(str6);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    };
                                    i2.O = charSequenceArr3;
                                    i2.N = onClickListener3;
                                    i2.show();
                                    ix0Var2.J = i2;
                                }
                            }
                            try {
                                str4 = URLDecoder.decode(str3.replaceAll("\\+", "%2b"), "UTF-8");
                            } catch (Exception e5) {
                                e = e5;
                                pj4.g(e, true);
                                str4 = str3;
                                i2.T = true;
                                i2.R = str4;
                                i2.S = false;
                                CharSequence[] charSequenceArr32 = {on6.M0(2131747400, null), on6.M0(2131754934, null), on6.M0(2131751721, null)};
                                DialogInterface.OnClickListener onClickListener32 = new DialogInterface.OnClickListener() { // from class: tw0
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i22) {
                                        byte b6 = b4;
                                        String str6 = str5;
                                        uw0 uw0Var2 = uw0Var;
                                        switch (b6) {
                                            case 0:
                                                ix0 ix0Var22 = uw0Var2.a;
                                                if (i22 != 0) {
                                                    if (i22 != 1) {
                                                        if (i22 == 2) {
                                                            cm.g(str6);
                                                            nx0 nx0Var = ix0Var22.U;
                                                            if (nx0Var != null) {
                                                                new d51(nx0Var, nx0Var.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                            if (guessFileName == null) {
                                                                guessFileName = "image.png";
                                                            }
                                                            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                            request.setMimeType("image/*");
                                                            request.setDescription(on6.M0(2131742347, null));
                                                            request.setNotificationVisibility(1);
                                                            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                            DownloadManager downloadManager = (DownloadManager) ix0Var22.getContext().getSystemService("download");
                                                            if (downloadManager != null) {
                                                                downloadManager.enqueue(request);
                                                            }
                                                            nx0 nx0Var2 = ix0Var22.U;
                                                            if (nx0Var2 != null) {
                                                                new d51(nx0Var2, nx0Var2.e).Q(R.raw.ic_download, 36, cm.V2(on6.a0(null, null, 2131742346, guessFileName))).k(true);
                                                                break;
                                                            }
                                                        } catch (Exception e32) {
                                                            pj4.g(e32, true);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent.putExtra("create_new_tab", true);
                                                        intent.putExtra("com.android.browser.application_id", ix0Var22.getContext().getPackageName());
                                                        ix0Var22.getContext().startActivity(intent);
                                                        break;
                                                    } catch (Exception e42) {
                                                        pj4.g(e42, true);
                                                        ix0Var22.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                                break;
                                            default:
                                                ix0 ix0Var3 = uw0Var2.a;
                                                if (i22 != 0) {
                                                    if (i22 != 1) {
                                                        if (i22 == 2) {
                                                            cm.g(str6);
                                                            nx0 nx0Var3 = ix0Var3.U;
                                                            if (nx0Var3 != null) {
                                                                new d51(nx0Var3, nx0Var3.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent2.putExtra("create_new_tab", true);
                                                            intent2.putExtra("com.android.browser.application_id", ix0Var3.getContext().getPackageName());
                                                            ix0Var3.getContext().startActivity(intent2);
                                                            break;
                                                        } catch (Exception e52) {
                                                            pj4.g(e52, true);
                                                            ix0Var3.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    ix0Var3.loadUrl(str6);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                i2.O = charSequenceArr32;
                                i2.N = onClickListener32;
                                i2.show();
                                ix0Var2.J = i2;
                            }
                            i2.T = true;
                            i2.R = str4;
                            i2.S = false;
                            CharSequence[] charSequenceArr322 = {on6.M0(2131747400, null), on6.M0(2131754934, null), on6.M0(2131751721, null)};
                            DialogInterface.OnClickListener onClickListener322 = new DialogInterface.OnClickListener() { // from class: tw0
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i22) {
                                    byte b6 = b4;
                                    String str6 = str5;
                                    uw0 uw0Var2 = uw0Var;
                                    switch (b6) {
                                        case 0:
                                            ix0 ix0Var22 = uw0Var2.a;
                                            if (i22 != 0) {
                                                if (i22 != 1) {
                                                    if (i22 == 2) {
                                                        cm.g(str6);
                                                        nx0 nx0Var = ix0Var22.U;
                                                        if (nx0Var != null) {
                                                            new d51(nx0Var, nx0Var.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                        if (guessFileName == null) {
                                                            guessFileName = "image.png";
                                                        }
                                                        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                        request.setMimeType("image/*");
                                                        request.setDescription(on6.M0(2131742347, null));
                                                        request.setNotificationVisibility(1);
                                                        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                        DownloadManager downloadManager = (DownloadManager) ix0Var22.getContext().getSystemService("download");
                                                        if (downloadManager != null) {
                                                            downloadManager.enqueue(request);
                                                        }
                                                        nx0 nx0Var2 = ix0Var22.U;
                                                        if (nx0Var2 != null) {
                                                            new d51(nx0Var2, nx0Var2.e).Q(R.raw.ic_download, 36, cm.V2(on6.a0(null, null, 2131742346, guessFileName))).k(true);
                                                            break;
                                                        }
                                                    } catch (Exception e32) {
                                                        pj4.g(e32, true);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent.putExtra("create_new_tab", true);
                                                    intent.putExtra("com.android.browser.application_id", ix0Var22.getContext().getPackageName());
                                                    ix0Var22.getContext().startActivity(intent);
                                                    break;
                                                } catch (Exception e42) {
                                                    pj4.g(e42, true);
                                                    ix0Var22.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                            break;
                                        default:
                                            ix0 ix0Var3 = uw0Var2.a;
                                            if (i22 != 0) {
                                                if (i22 != 1) {
                                                    if (i22 == 2) {
                                                        cm.g(str6);
                                                        nx0 nx0Var3 = ix0Var3.U;
                                                        if (nx0Var3 != null) {
                                                            new d51(nx0Var3, nx0Var3.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent2.putExtra("create_new_tab", true);
                                                        intent2.putExtra("com.android.browser.application_id", ix0Var3.getContext().getPackageName());
                                                        ix0Var3.getContext().startActivity(intent2);
                                                        break;
                                                    } catch (Exception e52) {
                                                        pj4.g(e52, true);
                                                        ix0Var3.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                ix0Var3.loadUrl(str6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            i2.O = charSequenceArr322;
                            i2.N = onClickListener322;
                            i2.show();
                            ix0Var2.J = i2;
                    }
                }
            });
            return true;
        }
        if (hitTestResult.getType() != 5) {
            return false;
        }
        final String extra2 = hitTestResult.getExtra();
        cm.f3(new Runnable(this) { // from class: sw0
            public final /* synthetic */ uw0 b;

            {
                this.b = this;
            }

            /* JADX WARN: Can't wrap try/catch for region: R(8:22|23|24|(4:28|30|31|32)|37|30|31|32) */
            /* JADX WARN: Code restructure failed: missing block: B:35:0x00ae, code lost:
            
                r4 = e;
             */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                String str;
                String str2;
                Uri parse;
                String str3;
                String str4;
                byte b3 = b2;
                final String str5 = extra2;
                final uw0 uw0Var = this.b;
                final byte b4 = 0;
                final byte b5 = 1;
                switch (b3) {
                    case 0:
                        ix0 ix0Var = uw0Var.a;
                        jz0 i = le9.i(1, null, ix0Var.getContext(), false);
                        try {
                            parse = Uri.parse(str5);
                        } catch (Exception e) {
                            try {
                                pj4.g(e, false);
                            } catch (Exception e2) {
                                e = e2;
                                str = str5;
                                pj4.g(e, true);
                                str2 = str;
                                i.T = true;
                                i.R = str2;
                                i.S = false;
                                CharSequence[] charSequenceArr22 = {on6.M0(2131747398, null), on6.M0(2131747400, null), on6.M0(2131751726, null)};
                                DialogInterface.OnClickListener onClickListener22 = new DialogInterface.OnClickListener() { // from class: tw0
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i22) {
                                        byte b6 = b5;
                                        String str6 = str5;
                                        uw0 uw0Var2 = uw0Var;
                                        switch (b6) {
                                            case 0:
                                                ix0 ix0Var22 = uw0Var2.a;
                                                if (i22 != 0) {
                                                    if (i22 != 1) {
                                                        if (i22 == 2) {
                                                            cm.g(str6);
                                                            nx0 nx0Var = ix0Var22.U;
                                                            if (nx0Var != null) {
                                                                new d51(nx0Var, nx0Var.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                            if (guessFileName == null) {
                                                                guessFileName = "image.png";
                                                            }
                                                            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                            request.setMimeType("image/*");
                                                            request.setDescription(on6.M0(2131742347, null));
                                                            request.setNotificationVisibility(1);
                                                            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                            DownloadManager downloadManager = (DownloadManager) ix0Var22.getContext().getSystemService("download");
                                                            if (downloadManager != null) {
                                                                downloadManager.enqueue(request);
                                                            }
                                                            nx0 nx0Var2 = ix0Var22.U;
                                                            if (nx0Var2 != null) {
                                                                new d51(nx0Var2, nx0Var2.e).Q(R.raw.ic_download, 36, cm.V2(on6.a0(null, null, 2131742346, guessFileName))).k(true);
                                                                break;
                                                            }
                                                        } catch (Exception e32) {
                                                            pj4.g(e32, true);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent.putExtra("create_new_tab", true);
                                                        intent.putExtra("com.android.browser.application_id", ix0Var22.getContext().getPackageName());
                                                        ix0Var22.getContext().startActivity(intent);
                                                        break;
                                                    } catch (Exception e42) {
                                                        pj4.g(e42, true);
                                                        ix0Var22.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                                break;
                                            default:
                                                ix0 ix0Var3 = uw0Var2.a;
                                                if (i22 != 0) {
                                                    if (i22 != 1) {
                                                        if (i22 == 2) {
                                                            cm.g(str6);
                                                            nx0 nx0Var3 = ix0Var3.U;
                                                            if (nx0Var3 != null) {
                                                                new d51(nx0Var3, nx0Var3.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent2.putExtra("create_new_tab", true);
                                                            intent2.putExtra("com.android.browser.application_id", ix0Var3.getContext().getPackageName());
                                                            ix0Var3.getContext().startActivity(intent2);
                                                            break;
                                                        } catch (Exception e52) {
                                                            pj4.g(e52, true);
                                                            ix0Var3.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    ix0Var3.loadUrl(str6);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                i.O = charSequenceArr22;
                                i.N = onClickListener22;
                                i.show();
                                ix0Var.J = i;
                                return;
                            }
                        }
                        if (parse != null && !parse.getScheme().equalsIgnoreCase("data")) {
                            str = l21.x(parse, null, null, l21.a(parse.getHost()), null);
                            str2 = URLDecoder.decode(str.replaceAll("\\+", "%2b"), "UTF-8");
                            i.T = true;
                            i.R = str2;
                            i.S = false;
                            CharSequence[] charSequenceArr222 = {on6.M0(2131747398, null), on6.M0(2131747400, null), on6.M0(2131751726, null)};
                            DialogInterface.OnClickListener onClickListener222 = new DialogInterface.OnClickListener() { // from class: tw0
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i22) {
                                    byte b6 = b5;
                                    String str6 = str5;
                                    uw0 uw0Var2 = uw0Var;
                                    switch (b6) {
                                        case 0:
                                            ix0 ix0Var22 = uw0Var2.a;
                                            if (i22 != 0) {
                                                if (i22 != 1) {
                                                    if (i22 == 2) {
                                                        cm.g(str6);
                                                        nx0 nx0Var = ix0Var22.U;
                                                        if (nx0Var != null) {
                                                            new d51(nx0Var, nx0Var.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                        if (guessFileName == null) {
                                                            guessFileName = "image.png";
                                                        }
                                                        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                        request.setMimeType("image/*");
                                                        request.setDescription(on6.M0(2131742347, null));
                                                        request.setNotificationVisibility(1);
                                                        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                        DownloadManager downloadManager = (DownloadManager) ix0Var22.getContext().getSystemService("download");
                                                        if (downloadManager != null) {
                                                            downloadManager.enqueue(request);
                                                        }
                                                        nx0 nx0Var2 = ix0Var22.U;
                                                        if (nx0Var2 != null) {
                                                            new d51(nx0Var2, nx0Var2.e).Q(R.raw.ic_download, 36, cm.V2(on6.a0(null, null, 2131742346, guessFileName))).k(true);
                                                            break;
                                                        }
                                                    } catch (Exception e32) {
                                                        pj4.g(e32, true);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent.putExtra("create_new_tab", true);
                                                    intent.putExtra("com.android.browser.application_id", ix0Var22.getContext().getPackageName());
                                                    ix0Var22.getContext().startActivity(intent);
                                                    break;
                                                } catch (Exception e42) {
                                                    pj4.g(e42, true);
                                                    ix0Var22.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                            break;
                                        default:
                                            ix0 ix0Var3 = uw0Var2.a;
                                            if (i22 != 0) {
                                                if (i22 != 1) {
                                                    if (i22 == 2) {
                                                        cm.g(str6);
                                                        nx0 nx0Var3 = ix0Var3.U;
                                                        if (nx0Var3 != null) {
                                                            new d51(nx0Var3, nx0Var3.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent2.putExtra("create_new_tab", true);
                                                        intent2.putExtra("com.android.browser.application_id", ix0Var3.getContext().getPackageName());
                                                        ix0Var3.getContext().startActivity(intent2);
                                                        break;
                                                    } catch (Exception e52) {
                                                        pj4.g(e52, true);
                                                        ix0Var3.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                ix0Var3.loadUrl(str6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            i.O = charSequenceArr222;
                            i.N = onClickListener222;
                            i.show();
                            ix0Var.J = i;
                        }
                        str = str5;
                        str2 = URLDecoder.decode(str.replaceAll("\\+", "%2b"), "UTF-8");
                        i.T = true;
                        i.R = str2;
                        i.S = false;
                        CharSequence[] charSequenceArr2222 = {on6.M0(2131747398, null), on6.M0(2131747400, null), on6.M0(2131751726, null)};
                        DialogInterface.OnClickListener onClickListener2222 = new DialogInterface.OnClickListener() { // from class: tw0
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i22) {
                                byte b6 = b5;
                                String str6 = str5;
                                uw0 uw0Var2 = uw0Var;
                                switch (b6) {
                                    case 0:
                                        ix0 ix0Var22 = uw0Var2.a;
                                        if (i22 != 0) {
                                            if (i22 != 1) {
                                                if (i22 == 2) {
                                                    cm.g(str6);
                                                    nx0 nx0Var = ix0Var22.U;
                                                    if (nx0Var != null) {
                                                        new d51(nx0Var, nx0Var.e).k(false).k(true);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                    if (guessFileName == null) {
                                                        guessFileName = "image.png";
                                                    }
                                                    DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                    request.setMimeType("image/*");
                                                    request.setDescription(on6.M0(2131742347, null));
                                                    request.setNotificationVisibility(1);
                                                    request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                    DownloadManager downloadManager = (DownloadManager) ix0Var22.getContext().getSystemService("download");
                                                    if (downloadManager != null) {
                                                        downloadManager.enqueue(request);
                                                    }
                                                    nx0 nx0Var2 = ix0Var22.U;
                                                    if (nx0Var2 != null) {
                                                        new d51(nx0Var2, nx0Var2.e).Q(R.raw.ic_download, 36, cm.V2(on6.a0(null, null, 2131742346, guessFileName))).k(true);
                                                        break;
                                                    }
                                                } catch (Exception e32) {
                                                    pj4.g(e32, true);
                                                    return;
                                                }
                                            }
                                        } else {
                                            try {
                                                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                intent.putExtra("create_new_tab", true);
                                                intent.putExtra("com.android.browser.application_id", ix0Var22.getContext().getPackageName());
                                                ix0Var22.getContext().startActivity(intent);
                                                break;
                                            } catch (Exception e42) {
                                                pj4.g(e42, true);
                                                ix0Var22.loadUrl(str6);
                                                return;
                                            }
                                        }
                                        break;
                                    default:
                                        ix0 ix0Var3 = uw0Var2.a;
                                        if (i22 != 0) {
                                            if (i22 != 1) {
                                                if (i22 == 2) {
                                                    cm.g(str6);
                                                    nx0 nx0Var3 = ix0Var3.U;
                                                    if (nx0Var3 != null) {
                                                        new d51(nx0Var3, nx0Var3.e).k(false).k(true);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent2.putExtra("create_new_tab", true);
                                                    intent2.putExtra("com.android.browser.application_id", ix0Var3.getContext().getPackageName());
                                                    ix0Var3.getContext().startActivity(intent2);
                                                    break;
                                                } catch (Exception e52) {
                                                    pj4.g(e52, true);
                                                    ix0Var3.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                        } else {
                                            ix0Var3.loadUrl(str6);
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                        i.O = charSequenceArr2222;
                        i.N = onClickListener2222;
                        i.show();
                        ix0Var.J = i;
                        break;
                    default:
                        ix0 ix0Var2 = uw0Var.a;
                        jz0 i2 = le9.i(1, null, ix0Var2.getContext(), false);
                        try {
                            Uri parse2 = Uri.parse(str5);
                            str3 = l21.x(parse2, null, null, l21.a(parse2.getHost()), null);
                        } catch (Exception e3) {
                            try {
                                pj4.g(e3, false);
                                str3 = str5;
                            } catch (Exception e4) {
                                e = e4;
                                str3 = str5;
                                pj4.g(e, true);
                                str4 = str3;
                                i2.T = true;
                                i2.R = str4;
                                i2.S = false;
                                CharSequence[] charSequenceArr322 = {on6.M0(2131747400, null), on6.M0(2131754934, null), on6.M0(2131751721, null)};
                                DialogInterface.OnClickListener onClickListener322 = new DialogInterface.OnClickListener() { // from class: tw0
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i22) {
                                        byte b6 = b4;
                                        String str6 = str5;
                                        uw0 uw0Var2 = uw0Var;
                                        switch (b6) {
                                            case 0:
                                                ix0 ix0Var22 = uw0Var2.a;
                                                if (i22 != 0) {
                                                    if (i22 != 1) {
                                                        if (i22 == 2) {
                                                            cm.g(str6);
                                                            nx0 nx0Var = ix0Var22.U;
                                                            if (nx0Var != null) {
                                                                new d51(nx0Var, nx0Var.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                            if (guessFileName == null) {
                                                                guessFileName = "image.png";
                                                            }
                                                            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                            request.setMimeType("image/*");
                                                            request.setDescription(on6.M0(2131742347, null));
                                                            request.setNotificationVisibility(1);
                                                            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                            DownloadManager downloadManager = (DownloadManager) ix0Var22.getContext().getSystemService("download");
                                                            if (downloadManager != null) {
                                                                downloadManager.enqueue(request);
                                                            }
                                                            nx0 nx0Var2 = ix0Var22.U;
                                                            if (nx0Var2 != null) {
                                                                new d51(nx0Var2, nx0Var2.e).Q(R.raw.ic_download, 36, cm.V2(on6.a0(null, null, 2131742346, guessFileName))).k(true);
                                                                break;
                                                            }
                                                        } catch (Exception e32) {
                                                            pj4.g(e32, true);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent.putExtra("create_new_tab", true);
                                                        intent.putExtra("com.android.browser.application_id", ix0Var22.getContext().getPackageName());
                                                        ix0Var22.getContext().startActivity(intent);
                                                        break;
                                                    } catch (Exception e42) {
                                                        pj4.g(e42, true);
                                                        ix0Var22.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                                break;
                                            default:
                                                ix0 ix0Var3 = uw0Var2.a;
                                                if (i22 != 0) {
                                                    if (i22 != 1) {
                                                        if (i22 == 2) {
                                                            cm.g(str6);
                                                            nx0 nx0Var3 = ix0Var3.U;
                                                            if (nx0Var3 != null) {
                                                                new d51(nx0Var3, nx0Var3.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent2.putExtra("create_new_tab", true);
                                                            intent2.putExtra("com.android.browser.application_id", ix0Var3.getContext().getPackageName());
                                                            ix0Var3.getContext().startActivity(intent2);
                                                            break;
                                                        } catch (Exception e52) {
                                                            pj4.g(e52, true);
                                                            ix0Var3.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    ix0Var3.loadUrl(str6);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                i2.O = charSequenceArr322;
                                i2.N = onClickListener322;
                                i2.show();
                                ix0Var2.J = i2;
                            }
                        }
                        try {
                            str4 = URLDecoder.decode(str3.replaceAll("\\+", "%2b"), "UTF-8");
                        } catch (Exception e5) {
                            e = e5;
                            pj4.g(e, true);
                            str4 = str3;
                            i2.T = true;
                            i2.R = str4;
                            i2.S = false;
                            CharSequence[] charSequenceArr3222 = {on6.M0(2131747400, null), on6.M0(2131754934, null), on6.M0(2131751721, null)};
                            DialogInterface.OnClickListener onClickListener3222 = new DialogInterface.OnClickListener() { // from class: tw0
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i22) {
                                    byte b6 = b4;
                                    String str6 = str5;
                                    uw0 uw0Var2 = uw0Var;
                                    switch (b6) {
                                        case 0:
                                            ix0 ix0Var22 = uw0Var2.a;
                                            if (i22 != 0) {
                                                if (i22 != 1) {
                                                    if (i22 == 2) {
                                                        cm.g(str6);
                                                        nx0 nx0Var = ix0Var22.U;
                                                        if (nx0Var != null) {
                                                            new d51(nx0Var, nx0Var.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                        if (guessFileName == null) {
                                                            guessFileName = "image.png";
                                                        }
                                                        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                        request.setMimeType("image/*");
                                                        request.setDescription(on6.M0(2131742347, null));
                                                        request.setNotificationVisibility(1);
                                                        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                        DownloadManager downloadManager = (DownloadManager) ix0Var22.getContext().getSystemService("download");
                                                        if (downloadManager != null) {
                                                            downloadManager.enqueue(request);
                                                        }
                                                        nx0 nx0Var2 = ix0Var22.U;
                                                        if (nx0Var2 != null) {
                                                            new d51(nx0Var2, nx0Var2.e).Q(R.raw.ic_download, 36, cm.V2(on6.a0(null, null, 2131742346, guessFileName))).k(true);
                                                            break;
                                                        }
                                                    } catch (Exception e32) {
                                                        pj4.g(e32, true);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent.putExtra("create_new_tab", true);
                                                    intent.putExtra("com.android.browser.application_id", ix0Var22.getContext().getPackageName());
                                                    ix0Var22.getContext().startActivity(intent);
                                                    break;
                                                } catch (Exception e42) {
                                                    pj4.g(e42, true);
                                                    ix0Var22.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                            break;
                                        default:
                                            ix0 ix0Var3 = uw0Var2.a;
                                            if (i22 != 0) {
                                                if (i22 != 1) {
                                                    if (i22 == 2) {
                                                        cm.g(str6);
                                                        nx0 nx0Var3 = ix0Var3.U;
                                                        if (nx0Var3 != null) {
                                                            new d51(nx0Var3, nx0Var3.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent2.putExtra("create_new_tab", true);
                                                        intent2.putExtra("com.android.browser.application_id", ix0Var3.getContext().getPackageName());
                                                        ix0Var3.getContext().startActivity(intent2);
                                                        break;
                                                    } catch (Exception e52) {
                                                        pj4.g(e52, true);
                                                        ix0Var3.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                ix0Var3.loadUrl(str6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            i2.O = charSequenceArr3222;
                            i2.N = onClickListener3222;
                            i2.show();
                            ix0Var2.J = i2;
                        }
                        i2.T = true;
                        i2.R = str4;
                        i2.S = false;
                        CharSequence[] charSequenceArr32222 = {on6.M0(2131747400, null), on6.M0(2131754934, null), on6.M0(2131751721, null)};
                        DialogInterface.OnClickListener onClickListener32222 = new DialogInterface.OnClickListener() { // from class: tw0
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i22) {
                                byte b6 = b4;
                                String str6 = str5;
                                uw0 uw0Var2 = uw0Var;
                                switch (b6) {
                                    case 0:
                                        ix0 ix0Var22 = uw0Var2.a;
                                        if (i22 != 0) {
                                            if (i22 != 1) {
                                                if (i22 == 2) {
                                                    cm.g(str6);
                                                    nx0 nx0Var = ix0Var22.U;
                                                    if (nx0Var != null) {
                                                        new d51(nx0Var, nx0Var.e).k(false).k(true);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    String guessFileName = URLUtil.guessFileName(str6, null, "image/*");
                                                    if (guessFileName == null) {
                                                        guessFileName = "image.png";
                                                    }
                                                    DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str6));
                                                    request.setMimeType("image/*");
                                                    request.setDescription(on6.M0(2131742347, null));
                                                    request.setNotificationVisibility(1);
                                                    request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                    DownloadManager downloadManager = (DownloadManager) ix0Var22.getContext().getSystemService("download");
                                                    if (downloadManager != null) {
                                                        downloadManager.enqueue(request);
                                                    }
                                                    nx0 nx0Var2 = ix0Var22.U;
                                                    if (nx0Var2 != null) {
                                                        new d51(nx0Var2, nx0Var2.e).Q(R.raw.ic_download, 36, cm.V2(on6.a0(null, null, 2131742346, guessFileName))).k(true);
                                                        break;
                                                    }
                                                } catch (Exception e32) {
                                                    pj4.g(e32, true);
                                                    return;
                                                }
                                            }
                                        } else {
                                            try {
                                                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                intent.putExtra("create_new_tab", true);
                                                intent.putExtra("com.android.browser.application_id", ix0Var22.getContext().getPackageName());
                                                ix0Var22.getContext().startActivity(intent);
                                                break;
                                            } catch (Exception e42) {
                                                pj4.g(e42, true);
                                                ix0Var22.loadUrl(str6);
                                                return;
                                            }
                                        }
                                        break;
                                    default:
                                        ix0 ix0Var3 = uw0Var2.a;
                                        if (i22 != 0) {
                                            if (i22 != 1) {
                                                if (i22 == 2) {
                                                    cm.g(str6);
                                                    nx0 nx0Var3 = ix0Var3.U;
                                                    if (nx0Var3 != null) {
                                                        new d51(nx0Var3, nx0Var3.e).k(false).k(true);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent2.putExtra("create_new_tab", true);
                                                    intent2.putExtra("com.android.browser.application_id", ix0Var3.getContext().getPackageName());
                                                    ix0Var3.getContext().startActivity(intent2);
                                                    break;
                                                } catch (Exception e52) {
                                                    pj4.g(e52, true);
                                                    ix0Var3.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                        } else {
                                            ix0Var3.loadUrl(str6);
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                        i2.O = charSequenceArr32222;
                        i2.N = onClickListener32222;
                        i2.show();
                        ix0Var2.J = i2;
                }
            }
        });
        return true;
    }
}
