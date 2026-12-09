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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class hw0 implements View.OnLongClickListener {
    public final /* synthetic */ vw0 a;

    public hw0(vw0 vw0Var) {
        this.a = vw0Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        WebView.HitTestResult hitTestResult = this.a.getHitTestResult();
        final byte b = 0;
        final byte b2 = 1;
        if (hitTestResult.getType() == 7) {
            final String extra = hitTestResult.getExtra();
            bm.f3(new Runnable(this) { // from class: fw0
                public final /* synthetic */ hw0 b;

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
                    final hw0 hw0Var = this.b;
                    final byte b4 = 0;
                    final byte b5 = 1;
                    switch (b3) {
                        case 0:
                            vw0 vw0Var = hw0Var.a;
                            vy0 h = op9.h(1, null, vw0Var.getContext(), false);
                            try {
                                parse = Uri.parse(str5);
                            } catch (Exception e) {
                                try {
                                    mf4.g(e, false);
                                } catch (Exception e2) {
                                    e = e2;
                                    str = str5;
                                    mf4.g(e, true);
                                    str2 = str;
                                    h.Q = true;
                                    h.O = str2;
                                    h.P = false;
                                    CharSequence[] charSequenceArr = {kh6.M0(2131747458, null), kh6.M0(2131747460, null), kh6.M0(2131751725, null)};
                                    DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: gw0
                                        @Override // android.content.DialogInterface.OnClickListener
                                        public final void onClick(DialogInterface dialogInterface, int i) {
                                            byte b6 = b5;
                                            String str6 = str5;
                                            hw0 hw0Var2 = hw0Var;
                                            switch (b6) {
                                                case 0:
                                                    vw0 vw0Var2 = hw0Var2.a;
                                                    if (i != 0) {
                                                        if (i != 1) {
                                                            if (i == 2) {
                                                                bm.g(str6);
                                                                zw0 zw0Var = vw0Var2.R;
                                                                if (zw0Var != null) {
                                                                    new m41(zw0Var, zw0Var.e).k(false).k(true);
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
                                                                request.setDescription(kh6.M0(2131742419, null));
                                                                request.setNotificationVisibility(1);
                                                                request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                                DownloadManager downloadManager = (DownloadManager) vw0Var2.getContext().getSystemService("download");
                                                                if (downloadManager != null) {
                                                                    downloadManager.enqueue(request);
                                                                }
                                                                zw0 zw0Var2 = vw0Var2.R;
                                                                if (zw0Var2 != null) {
                                                                    new m41(zw0Var2, zw0Var2.e).Q(R.raw.ic_download, 36, bm.V2(kh6.a0(null, null, 2131742418, guessFileName))).k(true);
                                                                    break;
                                                                }
                                                            } catch (Exception e3) {
                                                                mf4.g(e3, true);
                                                                return;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent.putExtra("create_new_tab", true);
                                                            intent.putExtra("com.android.browser.application_id", vw0Var2.getContext().getPackageName());
                                                            vw0Var2.getContext().startActivity(intent);
                                                            break;
                                                        } catch (Exception e4) {
                                                            mf4.g(e4, true);
                                                            vw0Var2.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    vw0 vw0Var3 = hw0Var2.a;
                                                    if (i != 0) {
                                                        if (i != 1) {
                                                            if (i == 2) {
                                                                bm.g(str6);
                                                                zw0 zw0Var3 = vw0Var3.R;
                                                                if (zw0Var3 != null) {
                                                                    new m41(zw0Var3, zw0Var3.e).k(false).k(true);
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            try {
                                                                Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                                intent2.putExtra("create_new_tab", true);
                                                                intent2.putExtra("com.android.browser.application_id", vw0Var3.getContext().getPackageName());
                                                                vw0Var3.getContext().startActivity(intent2);
                                                                break;
                                                            } catch (Exception e5) {
                                                                mf4.g(e5, true);
                                                                vw0Var3.loadUrl(str6);
                                                                return;
                                                            }
                                                        }
                                                    } else {
                                                        vw0Var3.loadUrl(str6);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    };
                                    h.L = charSequenceArr;
                                    h.K = onClickListener;
                                    h.show();
                                    vw0Var.G = h;
                                    return;
                                }
                            }
                            if (parse != null && !parse.getScheme().equalsIgnoreCase("data")) {
                                str = v11.x(parse, null, null, v11.a(parse.getHost()), null);
                                str2 = URLDecoder.decode(str.replaceAll("\\+", "%2b"), "UTF-8");
                                h.Q = true;
                                h.O = str2;
                                h.P = false;
                                CharSequence[] charSequenceArr2 = {kh6.M0(2131747458, null), kh6.M0(2131747460, null), kh6.M0(2131751725, null)};
                                DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: gw0
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i) {
                                        byte b6 = b5;
                                        String str6 = str5;
                                        hw0 hw0Var2 = hw0Var;
                                        switch (b6) {
                                            case 0:
                                                vw0 vw0Var2 = hw0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            bm.g(str6);
                                                            zw0 zw0Var = vw0Var2.R;
                                                            if (zw0Var != null) {
                                                                new m41(zw0Var, zw0Var.e).k(false).k(true);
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
                                                            request.setDescription(kh6.M0(2131742419, null));
                                                            request.setNotificationVisibility(1);
                                                            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                            DownloadManager downloadManager = (DownloadManager) vw0Var2.getContext().getSystemService("download");
                                                            if (downloadManager != null) {
                                                                downloadManager.enqueue(request);
                                                            }
                                                            zw0 zw0Var2 = vw0Var2.R;
                                                            if (zw0Var2 != null) {
                                                                new m41(zw0Var2, zw0Var2.e).Q(R.raw.ic_download, 36, bm.V2(kh6.a0(null, null, 2131742418, guessFileName))).k(true);
                                                                break;
                                                            }
                                                        } catch (Exception e3) {
                                                            mf4.g(e3, true);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent.putExtra("create_new_tab", true);
                                                        intent.putExtra("com.android.browser.application_id", vw0Var2.getContext().getPackageName());
                                                        vw0Var2.getContext().startActivity(intent);
                                                        break;
                                                    } catch (Exception e4) {
                                                        mf4.g(e4, true);
                                                        vw0Var2.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                                break;
                                            default:
                                                vw0 vw0Var3 = hw0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            bm.g(str6);
                                                            zw0 zw0Var3 = vw0Var3.R;
                                                            if (zw0Var3 != null) {
                                                                new m41(zw0Var3, zw0Var3.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent2.putExtra("create_new_tab", true);
                                                            intent2.putExtra("com.android.browser.application_id", vw0Var3.getContext().getPackageName());
                                                            vw0Var3.getContext().startActivity(intent2);
                                                            break;
                                                        } catch (Exception e5) {
                                                            mf4.g(e5, true);
                                                            vw0Var3.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    vw0Var3.loadUrl(str6);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                h.L = charSequenceArr2;
                                h.K = onClickListener2;
                                h.show();
                                vw0Var.G = h;
                            }
                            str = str5;
                            str2 = URLDecoder.decode(str.replaceAll("\\+", "%2b"), "UTF-8");
                            h.Q = true;
                            h.O = str2;
                            h.P = false;
                            CharSequence[] charSequenceArr22 = {kh6.M0(2131747458, null), kh6.M0(2131747460, null), kh6.M0(2131751725, null)};
                            DialogInterface.OnClickListener onClickListener22 = new DialogInterface.OnClickListener() { // from class: gw0
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i) {
                                    byte b6 = b5;
                                    String str6 = str5;
                                    hw0 hw0Var2 = hw0Var;
                                    switch (b6) {
                                        case 0:
                                            vw0 vw0Var2 = hw0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        bm.g(str6);
                                                        zw0 zw0Var = vw0Var2.R;
                                                        if (zw0Var != null) {
                                                            new m41(zw0Var, zw0Var.e).k(false).k(true);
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
                                                        request.setDescription(kh6.M0(2131742419, null));
                                                        request.setNotificationVisibility(1);
                                                        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                        DownloadManager downloadManager = (DownloadManager) vw0Var2.getContext().getSystemService("download");
                                                        if (downloadManager != null) {
                                                            downloadManager.enqueue(request);
                                                        }
                                                        zw0 zw0Var2 = vw0Var2.R;
                                                        if (zw0Var2 != null) {
                                                            new m41(zw0Var2, zw0Var2.e).Q(R.raw.ic_download, 36, bm.V2(kh6.a0(null, null, 2131742418, guessFileName))).k(true);
                                                            break;
                                                        }
                                                    } catch (Exception e3) {
                                                        mf4.g(e3, true);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent.putExtra("create_new_tab", true);
                                                    intent.putExtra("com.android.browser.application_id", vw0Var2.getContext().getPackageName());
                                                    vw0Var2.getContext().startActivity(intent);
                                                    break;
                                                } catch (Exception e4) {
                                                    mf4.g(e4, true);
                                                    vw0Var2.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                            break;
                                        default:
                                            vw0 vw0Var3 = hw0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        bm.g(str6);
                                                        zw0 zw0Var3 = vw0Var3.R;
                                                        if (zw0Var3 != null) {
                                                            new m41(zw0Var3, zw0Var3.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent2.putExtra("create_new_tab", true);
                                                        intent2.putExtra("com.android.browser.application_id", vw0Var3.getContext().getPackageName());
                                                        vw0Var3.getContext().startActivity(intent2);
                                                        break;
                                                    } catch (Exception e5) {
                                                        mf4.g(e5, true);
                                                        vw0Var3.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                vw0Var3.loadUrl(str6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            h.L = charSequenceArr22;
                            h.K = onClickListener22;
                            h.show();
                            vw0Var.G = h;
                            break;
                        default:
                            vw0 vw0Var2 = hw0Var.a;
                            vy0 h2 = op9.h(1, null, vw0Var2.getContext(), false);
                            try {
                                Uri parse2 = Uri.parse(str5);
                                str3 = v11.x(parse2, null, null, v11.a(parse2.getHost()), null);
                            } catch (Exception e3) {
                                try {
                                    mf4.g(e3, false);
                                    str3 = str5;
                                } catch (Exception e4) {
                                    e = e4;
                                    str3 = str5;
                                    mf4.g(e, true);
                                    str4 = str3;
                                    h2.Q = true;
                                    h2.O = str4;
                                    h2.P = false;
                                    CharSequence[] charSequenceArr3 = {kh6.M0(2131747460, null), kh6.M0(2131754934, null), kh6.M0(2131751720, null)};
                                    DialogInterface.OnClickListener onClickListener3 = new DialogInterface.OnClickListener() { // from class: gw0
                                        @Override // android.content.DialogInterface.OnClickListener
                                        public final void onClick(DialogInterface dialogInterface, int i) {
                                            byte b6 = b4;
                                            String str6 = str5;
                                            hw0 hw0Var2 = hw0Var;
                                            switch (b6) {
                                                case 0:
                                                    vw0 vw0Var22 = hw0Var2.a;
                                                    if (i != 0) {
                                                        if (i != 1) {
                                                            if (i == 2) {
                                                                bm.g(str6);
                                                                zw0 zw0Var = vw0Var22.R;
                                                                if (zw0Var != null) {
                                                                    new m41(zw0Var, zw0Var.e).k(false).k(true);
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
                                                                request.setDescription(kh6.M0(2131742419, null));
                                                                request.setNotificationVisibility(1);
                                                                request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                                DownloadManager downloadManager = (DownloadManager) vw0Var22.getContext().getSystemService("download");
                                                                if (downloadManager != null) {
                                                                    downloadManager.enqueue(request);
                                                                }
                                                                zw0 zw0Var2 = vw0Var22.R;
                                                                if (zw0Var2 != null) {
                                                                    new m41(zw0Var2, zw0Var2.e).Q(R.raw.ic_download, 36, bm.V2(kh6.a0(null, null, 2131742418, guessFileName))).k(true);
                                                                    break;
                                                                }
                                                            } catch (Exception e32) {
                                                                mf4.g(e32, true);
                                                                return;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent.putExtra("create_new_tab", true);
                                                            intent.putExtra("com.android.browser.application_id", vw0Var22.getContext().getPackageName());
                                                            vw0Var22.getContext().startActivity(intent);
                                                            break;
                                                        } catch (Exception e42) {
                                                            mf4.g(e42, true);
                                                            vw0Var22.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    vw0 vw0Var3 = hw0Var2.a;
                                                    if (i != 0) {
                                                        if (i != 1) {
                                                            if (i == 2) {
                                                                bm.g(str6);
                                                                zw0 zw0Var3 = vw0Var3.R;
                                                                if (zw0Var3 != null) {
                                                                    new m41(zw0Var3, zw0Var3.e).k(false).k(true);
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            try {
                                                                Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                                intent2.putExtra("create_new_tab", true);
                                                                intent2.putExtra("com.android.browser.application_id", vw0Var3.getContext().getPackageName());
                                                                vw0Var3.getContext().startActivity(intent2);
                                                                break;
                                                            } catch (Exception e5) {
                                                                mf4.g(e5, true);
                                                                vw0Var3.loadUrl(str6);
                                                                return;
                                                            }
                                                        }
                                                    } else {
                                                        vw0Var3.loadUrl(str6);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    };
                                    h2.L = charSequenceArr3;
                                    h2.K = onClickListener3;
                                    h2.show();
                                    vw0Var2.G = h2;
                                }
                            }
                            try {
                                str4 = URLDecoder.decode(str3.replaceAll("\\+", "%2b"), "UTF-8");
                            } catch (Exception e5) {
                                e = e5;
                                mf4.g(e, true);
                                str4 = str3;
                                h2.Q = true;
                                h2.O = str4;
                                h2.P = false;
                                CharSequence[] charSequenceArr32 = {kh6.M0(2131747460, null), kh6.M0(2131754934, null), kh6.M0(2131751720, null)};
                                DialogInterface.OnClickListener onClickListener32 = new DialogInterface.OnClickListener() { // from class: gw0
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i) {
                                        byte b6 = b4;
                                        String str6 = str5;
                                        hw0 hw0Var2 = hw0Var;
                                        switch (b6) {
                                            case 0:
                                                vw0 vw0Var22 = hw0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            bm.g(str6);
                                                            zw0 zw0Var = vw0Var22.R;
                                                            if (zw0Var != null) {
                                                                new m41(zw0Var, zw0Var.e).k(false).k(true);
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
                                                            request.setDescription(kh6.M0(2131742419, null));
                                                            request.setNotificationVisibility(1);
                                                            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                            DownloadManager downloadManager = (DownloadManager) vw0Var22.getContext().getSystemService("download");
                                                            if (downloadManager != null) {
                                                                downloadManager.enqueue(request);
                                                            }
                                                            zw0 zw0Var2 = vw0Var22.R;
                                                            if (zw0Var2 != null) {
                                                                new m41(zw0Var2, zw0Var2.e).Q(R.raw.ic_download, 36, bm.V2(kh6.a0(null, null, 2131742418, guessFileName))).k(true);
                                                                break;
                                                            }
                                                        } catch (Exception e32) {
                                                            mf4.g(e32, true);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent.putExtra("create_new_tab", true);
                                                        intent.putExtra("com.android.browser.application_id", vw0Var22.getContext().getPackageName());
                                                        vw0Var22.getContext().startActivity(intent);
                                                        break;
                                                    } catch (Exception e42) {
                                                        mf4.g(e42, true);
                                                        vw0Var22.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                                break;
                                            default:
                                                vw0 vw0Var3 = hw0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            bm.g(str6);
                                                            zw0 zw0Var3 = vw0Var3.R;
                                                            if (zw0Var3 != null) {
                                                                new m41(zw0Var3, zw0Var3.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent2.putExtra("create_new_tab", true);
                                                            intent2.putExtra("com.android.browser.application_id", vw0Var3.getContext().getPackageName());
                                                            vw0Var3.getContext().startActivity(intent2);
                                                            break;
                                                        } catch (Exception e52) {
                                                            mf4.g(e52, true);
                                                            vw0Var3.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    vw0Var3.loadUrl(str6);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                h2.L = charSequenceArr32;
                                h2.K = onClickListener32;
                                h2.show();
                                vw0Var2.G = h2;
                            }
                            h2.Q = true;
                            h2.O = str4;
                            h2.P = false;
                            CharSequence[] charSequenceArr322 = {kh6.M0(2131747460, null), kh6.M0(2131754934, null), kh6.M0(2131751720, null)};
                            DialogInterface.OnClickListener onClickListener322 = new DialogInterface.OnClickListener() { // from class: gw0
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i) {
                                    byte b6 = b4;
                                    String str6 = str5;
                                    hw0 hw0Var2 = hw0Var;
                                    switch (b6) {
                                        case 0:
                                            vw0 vw0Var22 = hw0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        bm.g(str6);
                                                        zw0 zw0Var = vw0Var22.R;
                                                        if (zw0Var != null) {
                                                            new m41(zw0Var, zw0Var.e).k(false).k(true);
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
                                                        request.setDescription(kh6.M0(2131742419, null));
                                                        request.setNotificationVisibility(1);
                                                        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                        DownloadManager downloadManager = (DownloadManager) vw0Var22.getContext().getSystemService("download");
                                                        if (downloadManager != null) {
                                                            downloadManager.enqueue(request);
                                                        }
                                                        zw0 zw0Var2 = vw0Var22.R;
                                                        if (zw0Var2 != null) {
                                                            new m41(zw0Var2, zw0Var2.e).Q(R.raw.ic_download, 36, bm.V2(kh6.a0(null, null, 2131742418, guessFileName))).k(true);
                                                            break;
                                                        }
                                                    } catch (Exception e32) {
                                                        mf4.g(e32, true);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent.putExtra("create_new_tab", true);
                                                    intent.putExtra("com.android.browser.application_id", vw0Var22.getContext().getPackageName());
                                                    vw0Var22.getContext().startActivity(intent);
                                                    break;
                                                } catch (Exception e42) {
                                                    mf4.g(e42, true);
                                                    vw0Var22.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                            break;
                                        default:
                                            vw0 vw0Var3 = hw0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        bm.g(str6);
                                                        zw0 zw0Var3 = vw0Var3.R;
                                                        if (zw0Var3 != null) {
                                                            new m41(zw0Var3, zw0Var3.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent2.putExtra("create_new_tab", true);
                                                        intent2.putExtra("com.android.browser.application_id", vw0Var3.getContext().getPackageName());
                                                        vw0Var3.getContext().startActivity(intent2);
                                                        break;
                                                    } catch (Exception e52) {
                                                        mf4.g(e52, true);
                                                        vw0Var3.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                vw0Var3.loadUrl(str6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            h2.L = charSequenceArr322;
                            h2.K = onClickListener322;
                            h2.show();
                            vw0Var2.G = h2;
                    }
                }
            });
            return true;
        }
        if (hitTestResult.getType() != 5) {
            return false;
        }
        final String extra2 = hitTestResult.getExtra();
        bm.f3(new Runnable(this) { // from class: fw0
            public final /* synthetic */ hw0 b;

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
                final hw0 hw0Var = this.b;
                final byte b4 = 0;
                final byte b5 = 1;
                switch (b3) {
                    case 0:
                        vw0 vw0Var = hw0Var.a;
                        vy0 h = op9.h(1, null, vw0Var.getContext(), false);
                        try {
                            parse = Uri.parse(str5);
                        } catch (Exception e) {
                            try {
                                mf4.g(e, false);
                            } catch (Exception e2) {
                                e = e2;
                                str = str5;
                                mf4.g(e, true);
                                str2 = str;
                                h.Q = true;
                                h.O = str2;
                                h.P = false;
                                CharSequence[] charSequenceArr22 = {kh6.M0(2131747458, null), kh6.M0(2131747460, null), kh6.M0(2131751725, null)};
                                DialogInterface.OnClickListener onClickListener22 = new DialogInterface.OnClickListener() { // from class: gw0
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i) {
                                        byte b6 = b5;
                                        String str6 = str5;
                                        hw0 hw0Var2 = hw0Var;
                                        switch (b6) {
                                            case 0:
                                                vw0 vw0Var22 = hw0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            bm.g(str6);
                                                            zw0 zw0Var = vw0Var22.R;
                                                            if (zw0Var != null) {
                                                                new m41(zw0Var, zw0Var.e).k(false).k(true);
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
                                                            request.setDescription(kh6.M0(2131742419, null));
                                                            request.setNotificationVisibility(1);
                                                            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                            DownloadManager downloadManager = (DownloadManager) vw0Var22.getContext().getSystemService("download");
                                                            if (downloadManager != null) {
                                                                downloadManager.enqueue(request);
                                                            }
                                                            zw0 zw0Var2 = vw0Var22.R;
                                                            if (zw0Var2 != null) {
                                                                new m41(zw0Var2, zw0Var2.e).Q(R.raw.ic_download, 36, bm.V2(kh6.a0(null, null, 2131742418, guessFileName))).k(true);
                                                                break;
                                                            }
                                                        } catch (Exception e32) {
                                                            mf4.g(e32, true);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent.putExtra("create_new_tab", true);
                                                        intent.putExtra("com.android.browser.application_id", vw0Var22.getContext().getPackageName());
                                                        vw0Var22.getContext().startActivity(intent);
                                                        break;
                                                    } catch (Exception e42) {
                                                        mf4.g(e42, true);
                                                        vw0Var22.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                                break;
                                            default:
                                                vw0 vw0Var3 = hw0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            bm.g(str6);
                                                            zw0 zw0Var3 = vw0Var3.R;
                                                            if (zw0Var3 != null) {
                                                                new m41(zw0Var3, zw0Var3.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent2.putExtra("create_new_tab", true);
                                                            intent2.putExtra("com.android.browser.application_id", vw0Var3.getContext().getPackageName());
                                                            vw0Var3.getContext().startActivity(intent2);
                                                            break;
                                                        } catch (Exception e52) {
                                                            mf4.g(e52, true);
                                                            vw0Var3.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    vw0Var3.loadUrl(str6);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                h.L = charSequenceArr22;
                                h.K = onClickListener22;
                                h.show();
                                vw0Var.G = h;
                                return;
                            }
                        }
                        if (parse != null && !parse.getScheme().equalsIgnoreCase("data")) {
                            str = v11.x(parse, null, null, v11.a(parse.getHost()), null);
                            str2 = URLDecoder.decode(str.replaceAll("\\+", "%2b"), "UTF-8");
                            h.Q = true;
                            h.O = str2;
                            h.P = false;
                            CharSequence[] charSequenceArr222 = {kh6.M0(2131747458, null), kh6.M0(2131747460, null), kh6.M0(2131751725, null)};
                            DialogInterface.OnClickListener onClickListener222 = new DialogInterface.OnClickListener() { // from class: gw0
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i) {
                                    byte b6 = b5;
                                    String str6 = str5;
                                    hw0 hw0Var2 = hw0Var;
                                    switch (b6) {
                                        case 0:
                                            vw0 vw0Var22 = hw0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        bm.g(str6);
                                                        zw0 zw0Var = vw0Var22.R;
                                                        if (zw0Var != null) {
                                                            new m41(zw0Var, zw0Var.e).k(false).k(true);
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
                                                        request.setDescription(kh6.M0(2131742419, null));
                                                        request.setNotificationVisibility(1);
                                                        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                        DownloadManager downloadManager = (DownloadManager) vw0Var22.getContext().getSystemService("download");
                                                        if (downloadManager != null) {
                                                            downloadManager.enqueue(request);
                                                        }
                                                        zw0 zw0Var2 = vw0Var22.R;
                                                        if (zw0Var2 != null) {
                                                            new m41(zw0Var2, zw0Var2.e).Q(R.raw.ic_download, 36, bm.V2(kh6.a0(null, null, 2131742418, guessFileName))).k(true);
                                                            break;
                                                        }
                                                    } catch (Exception e32) {
                                                        mf4.g(e32, true);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent.putExtra("create_new_tab", true);
                                                    intent.putExtra("com.android.browser.application_id", vw0Var22.getContext().getPackageName());
                                                    vw0Var22.getContext().startActivity(intent);
                                                    break;
                                                } catch (Exception e42) {
                                                    mf4.g(e42, true);
                                                    vw0Var22.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                            break;
                                        default:
                                            vw0 vw0Var3 = hw0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        bm.g(str6);
                                                        zw0 zw0Var3 = vw0Var3.R;
                                                        if (zw0Var3 != null) {
                                                            new m41(zw0Var3, zw0Var3.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent2.putExtra("create_new_tab", true);
                                                        intent2.putExtra("com.android.browser.application_id", vw0Var3.getContext().getPackageName());
                                                        vw0Var3.getContext().startActivity(intent2);
                                                        break;
                                                    } catch (Exception e52) {
                                                        mf4.g(e52, true);
                                                        vw0Var3.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                vw0Var3.loadUrl(str6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            h.L = charSequenceArr222;
                            h.K = onClickListener222;
                            h.show();
                            vw0Var.G = h;
                        }
                        str = str5;
                        str2 = URLDecoder.decode(str.replaceAll("\\+", "%2b"), "UTF-8");
                        h.Q = true;
                        h.O = str2;
                        h.P = false;
                        CharSequence[] charSequenceArr2222 = {kh6.M0(2131747458, null), kh6.M0(2131747460, null), kh6.M0(2131751725, null)};
                        DialogInterface.OnClickListener onClickListener2222 = new DialogInterface.OnClickListener() { // from class: gw0
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i) {
                                byte b6 = b5;
                                String str6 = str5;
                                hw0 hw0Var2 = hw0Var;
                                switch (b6) {
                                    case 0:
                                        vw0 vw0Var22 = hw0Var2.a;
                                        if (i != 0) {
                                            if (i != 1) {
                                                if (i == 2) {
                                                    bm.g(str6);
                                                    zw0 zw0Var = vw0Var22.R;
                                                    if (zw0Var != null) {
                                                        new m41(zw0Var, zw0Var.e).k(false).k(true);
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
                                                    request.setDescription(kh6.M0(2131742419, null));
                                                    request.setNotificationVisibility(1);
                                                    request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                    DownloadManager downloadManager = (DownloadManager) vw0Var22.getContext().getSystemService("download");
                                                    if (downloadManager != null) {
                                                        downloadManager.enqueue(request);
                                                    }
                                                    zw0 zw0Var2 = vw0Var22.R;
                                                    if (zw0Var2 != null) {
                                                        new m41(zw0Var2, zw0Var2.e).Q(R.raw.ic_download, 36, bm.V2(kh6.a0(null, null, 2131742418, guessFileName))).k(true);
                                                        break;
                                                    }
                                                } catch (Exception e32) {
                                                    mf4.g(e32, true);
                                                    return;
                                                }
                                            }
                                        } else {
                                            try {
                                                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                intent.putExtra("create_new_tab", true);
                                                intent.putExtra("com.android.browser.application_id", vw0Var22.getContext().getPackageName());
                                                vw0Var22.getContext().startActivity(intent);
                                                break;
                                            } catch (Exception e42) {
                                                mf4.g(e42, true);
                                                vw0Var22.loadUrl(str6);
                                                return;
                                            }
                                        }
                                        break;
                                    default:
                                        vw0 vw0Var3 = hw0Var2.a;
                                        if (i != 0) {
                                            if (i != 1) {
                                                if (i == 2) {
                                                    bm.g(str6);
                                                    zw0 zw0Var3 = vw0Var3.R;
                                                    if (zw0Var3 != null) {
                                                        new m41(zw0Var3, zw0Var3.e).k(false).k(true);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent2.putExtra("create_new_tab", true);
                                                    intent2.putExtra("com.android.browser.application_id", vw0Var3.getContext().getPackageName());
                                                    vw0Var3.getContext().startActivity(intent2);
                                                    break;
                                                } catch (Exception e52) {
                                                    mf4.g(e52, true);
                                                    vw0Var3.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                        } else {
                                            vw0Var3.loadUrl(str6);
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                        h.L = charSequenceArr2222;
                        h.K = onClickListener2222;
                        h.show();
                        vw0Var.G = h;
                        break;
                    default:
                        vw0 vw0Var2 = hw0Var.a;
                        vy0 h2 = op9.h(1, null, vw0Var2.getContext(), false);
                        try {
                            Uri parse2 = Uri.parse(str5);
                            str3 = v11.x(parse2, null, null, v11.a(parse2.getHost()), null);
                        } catch (Exception e3) {
                            try {
                                mf4.g(e3, false);
                                str3 = str5;
                            } catch (Exception e4) {
                                e = e4;
                                str3 = str5;
                                mf4.g(e, true);
                                str4 = str3;
                                h2.Q = true;
                                h2.O = str4;
                                h2.P = false;
                                CharSequence[] charSequenceArr322 = {kh6.M0(2131747460, null), kh6.M0(2131754934, null), kh6.M0(2131751720, null)};
                                DialogInterface.OnClickListener onClickListener322 = new DialogInterface.OnClickListener() { // from class: gw0
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i) {
                                        byte b6 = b4;
                                        String str6 = str5;
                                        hw0 hw0Var2 = hw0Var;
                                        switch (b6) {
                                            case 0:
                                                vw0 vw0Var22 = hw0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            bm.g(str6);
                                                            zw0 zw0Var = vw0Var22.R;
                                                            if (zw0Var != null) {
                                                                new m41(zw0Var, zw0Var.e).k(false).k(true);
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
                                                            request.setDescription(kh6.M0(2131742419, null));
                                                            request.setNotificationVisibility(1);
                                                            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                            DownloadManager downloadManager = (DownloadManager) vw0Var22.getContext().getSystemService("download");
                                                            if (downloadManager != null) {
                                                                downloadManager.enqueue(request);
                                                            }
                                                            zw0 zw0Var2 = vw0Var22.R;
                                                            if (zw0Var2 != null) {
                                                                new m41(zw0Var2, zw0Var2.e).Q(R.raw.ic_download, 36, bm.V2(kh6.a0(null, null, 2131742418, guessFileName))).k(true);
                                                                break;
                                                            }
                                                        } catch (Exception e32) {
                                                            mf4.g(e32, true);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent.putExtra("create_new_tab", true);
                                                        intent.putExtra("com.android.browser.application_id", vw0Var22.getContext().getPackageName());
                                                        vw0Var22.getContext().startActivity(intent);
                                                        break;
                                                    } catch (Exception e42) {
                                                        mf4.g(e42, true);
                                                        vw0Var22.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                                break;
                                            default:
                                                vw0 vw0Var3 = hw0Var2.a;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i == 2) {
                                                            bm.g(str6);
                                                            zw0 zw0Var3 = vw0Var3.R;
                                                            if (zw0Var3 != null) {
                                                                new m41(zw0Var3, zw0Var3.e).k(false).k(true);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                            intent2.putExtra("create_new_tab", true);
                                                            intent2.putExtra("com.android.browser.application_id", vw0Var3.getContext().getPackageName());
                                                            vw0Var3.getContext().startActivity(intent2);
                                                            break;
                                                        } catch (Exception e52) {
                                                            mf4.g(e52, true);
                                                            vw0Var3.loadUrl(str6);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    vw0Var3.loadUrl(str6);
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                };
                                h2.L = charSequenceArr322;
                                h2.K = onClickListener322;
                                h2.show();
                                vw0Var2.G = h2;
                            }
                        }
                        try {
                            str4 = URLDecoder.decode(str3.replaceAll("\\+", "%2b"), "UTF-8");
                        } catch (Exception e5) {
                            e = e5;
                            mf4.g(e, true);
                            str4 = str3;
                            h2.Q = true;
                            h2.O = str4;
                            h2.P = false;
                            CharSequence[] charSequenceArr3222 = {kh6.M0(2131747460, null), kh6.M0(2131754934, null), kh6.M0(2131751720, null)};
                            DialogInterface.OnClickListener onClickListener3222 = new DialogInterface.OnClickListener() { // from class: gw0
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i) {
                                    byte b6 = b4;
                                    String str6 = str5;
                                    hw0 hw0Var2 = hw0Var;
                                    switch (b6) {
                                        case 0:
                                            vw0 vw0Var22 = hw0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        bm.g(str6);
                                                        zw0 zw0Var = vw0Var22.R;
                                                        if (zw0Var != null) {
                                                            new m41(zw0Var, zw0Var.e).k(false).k(true);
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
                                                        request.setDescription(kh6.M0(2131742419, null));
                                                        request.setNotificationVisibility(1);
                                                        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                        DownloadManager downloadManager = (DownloadManager) vw0Var22.getContext().getSystemService("download");
                                                        if (downloadManager != null) {
                                                            downloadManager.enqueue(request);
                                                        }
                                                        zw0 zw0Var2 = vw0Var22.R;
                                                        if (zw0Var2 != null) {
                                                            new m41(zw0Var2, zw0Var2.e).Q(R.raw.ic_download, 36, bm.V2(kh6.a0(null, null, 2131742418, guessFileName))).k(true);
                                                            break;
                                                        }
                                                    } catch (Exception e32) {
                                                        mf4.g(e32, true);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent.putExtra("create_new_tab", true);
                                                    intent.putExtra("com.android.browser.application_id", vw0Var22.getContext().getPackageName());
                                                    vw0Var22.getContext().startActivity(intent);
                                                    break;
                                                } catch (Exception e42) {
                                                    mf4.g(e42, true);
                                                    vw0Var22.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                            break;
                                        default:
                                            vw0 vw0Var3 = hw0Var2.a;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i == 2) {
                                                        bm.g(str6);
                                                        zw0 zw0Var3 = vw0Var3.R;
                                                        if (zw0Var3 != null) {
                                                            new m41(zw0Var3, zw0Var3.e).k(false).k(true);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                        intent2.putExtra("create_new_tab", true);
                                                        intent2.putExtra("com.android.browser.application_id", vw0Var3.getContext().getPackageName());
                                                        vw0Var3.getContext().startActivity(intent2);
                                                        break;
                                                    } catch (Exception e52) {
                                                        mf4.g(e52, true);
                                                        vw0Var3.loadUrl(str6);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                vw0Var3.loadUrl(str6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            };
                            h2.L = charSequenceArr3222;
                            h2.K = onClickListener3222;
                            h2.show();
                            vw0Var2.G = h2;
                        }
                        h2.Q = true;
                        h2.O = str4;
                        h2.P = false;
                        CharSequence[] charSequenceArr32222 = {kh6.M0(2131747460, null), kh6.M0(2131754934, null), kh6.M0(2131751720, null)};
                        DialogInterface.OnClickListener onClickListener32222 = new DialogInterface.OnClickListener() { // from class: gw0
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i) {
                                byte b6 = b4;
                                String str6 = str5;
                                hw0 hw0Var2 = hw0Var;
                                switch (b6) {
                                    case 0:
                                        vw0 vw0Var22 = hw0Var2.a;
                                        if (i != 0) {
                                            if (i != 1) {
                                                if (i == 2) {
                                                    bm.g(str6);
                                                    zw0 zw0Var = vw0Var22.R;
                                                    if (zw0Var != null) {
                                                        new m41(zw0Var, zw0Var.e).k(false).k(true);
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
                                                    request.setDescription(kh6.M0(2131742419, null));
                                                    request.setNotificationVisibility(1);
                                                    request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, guessFileName);
                                                    DownloadManager downloadManager = (DownloadManager) vw0Var22.getContext().getSystemService("download");
                                                    if (downloadManager != null) {
                                                        downloadManager.enqueue(request);
                                                    }
                                                    zw0 zw0Var2 = vw0Var22.R;
                                                    if (zw0Var2 != null) {
                                                        new m41(zw0Var2, zw0Var2.e).Q(R.raw.ic_download, 36, bm.V2(kh6.a0(null, null, 2131742418, guessFileName))).k(true);
                                                        break;
                                                    }
                                                } catch (Exception e32) {
                                                    mf4.g(e32, true);
                                                    return;
                                                }
                                            }
                                        } else {
                                            try {
                                                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                intent.putExtra("create_new_tab", true);
                                                intent.putExtra("com.android.browser.application_id", vw0Var22.getContext().getPackageName());
                                                vw0Var22.getContext().startActivity(intent);
                                                break;
                                            } catch (Exception e42) {
                                                mf4.g(e42, true);
                                                vw0Var22.loadUrl(str6);
                                                return;
                                            }
                                        }
                                        break;
                                    default:
                                        vw0 vw0Var3 = hw0Var2.a;
                                        if (i != 0) {
                                            if (i != 1) {
                                                if (i == 2) {
                                                    bm.g(str6);
                                                    zw0 zw0Var3 = vw0Var3.R;
                                                    if (zw0Var3 != null) {
                                                        new m41(zw0Var3, zw0Var3.e).k(false).k(true);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                try {
                                                    Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str6));
                                                    intent2.putExtra("create_new_tab", true);
                                                    intent2.putExtra("com.android.browser.application_id", vw0Var3.getContext().getPackageName());
                                                    vw0Var3.getContext().startActivity(intent2);
                                                    break;
                                                } catch (Exception e52) {
                                                    mf4.g(e52, true);
                                                    vw0Var3.loadUrl(str6);
                                                    return;
                                                }
                                            }
                                        } else {
                                            vw0Var3.loadUrl(str6);
                                            break;
                                        }
                                        break;
                                }
                            }
                        };
                        h2.L = charSequenceArr32222;
                        h2.K = onClickListener32222;
                        h2.show();
                        vw0Var2.G = h2;
                }
            }
        });
        return true;
    }
}
